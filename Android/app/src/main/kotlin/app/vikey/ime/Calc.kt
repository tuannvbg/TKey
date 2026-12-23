package app.vikey.ime

import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode

/** The quick calculator on the strip (1.0.41): type 150000*3+25000= and the strip offers the answer. Pure text in, text out,
 *  so it is tested without a phone. Numbers follow the typing language: in Vietnamese "." groups thousands and "," is the
 *  decimal mark (150.000, 2,5), in English the other way round; "3.5" in Vietnamese is still 3.5, as only a mark followed by
 *  exactly three digits reads as a thousands mark. */
object Calc {
    private val MC = MathContext(16, RoundingMode.HALF_EVEN)
    private const val ALLOWED = "0123456789.,+-*/^%()×÷xX \u00A0"
    private val TIMES = Regex("(?<=[0-9)%])\\s*[xX]\\s*(?=[0-9(])")   // 5x4: x between numbers is a times sign
    private val HUNDRED = BigDecimal(100)
    private val LIMIT = BigDecimal("1E15")

    /** Why a sum could not be answered: the strip says so in the user's language instead of staying silent. */
    enum class Problem { ONE_NUMBER, FORM, DIV_ZERO, NUMBER, BIG }
    private class CalcError(val problem: Problem) : Exception()

    /** The answers (none when there is a problem) or the problem. */
    class Outcome(val answers: List<String>, val problem: Problem?)

    /** The expression right before a trailing "=" at the end of text, or null. Words and other letters end it. */
    fun expressionBefore(before: String): String? = locate(before)?.first

    /** The expression, and whether a name sits right against it (x1=, a2=: an assignment, not a sum). */
    private fun locate(before: String): Pair<String, Boolean>? {
        if (!before.endsWith("=")) return null
        val end = before.length - 1
        var start = end
        while (start > 0 && end - start < 80 && before[start - 1] in ALLOWED) start--
        var sub = before.substring(start, end).replace(TIMES, "*").replace('×', '*').replace('÷', '/')
        var named = false
        val k = maxOf(sub.lastIndexOf('x'), sub.lastIndexOf('X'))
        if (k >= 0) {   // a letter x that is not a times sign ends the expression
            named = k + 1 < sub.length && !sub[k + 1].isWhitespace()
            sub = sub.substring(k + 1)
        }
        val trimmed = sub.trimStart(' ', '.', ',', '+', '*', '/', '^', '%', ')', '\u00A0')
        if (k < 0) {
            val pos = start + (sub.length - trimmed.length)
            named = pos > 0 && (before[pos - 1].isLetterOrDigit() || before[pos - 1] == '_')
        }
        val e = trimmed.trim()
        return if (e.isEmpty()) null else e to named
    }

    /** The value, or null when it is not a sum with at least one operator, divides by zero or has a bad number. */
    fun eval(expr: String, vi: Boolean): BigDecimal? = try { Parser(expr, vi).parse() } catch (_: Exception) { null }

    /** What the strip says for text ending in "=": the answer with thousands marks (and the plain one when it differs), or
     *  what is wrong with the sum. Null when it is not a sum at all (no digit, or a name like x1= right before it). */
    fun outcome(before: String, vi: Boolean): Outcome? {
        val (e, named) = locate(before) ?: return null
        if (e.none { it.isDigit() }) return null
        try {
            val v = Parser(e, vi).parse()
            return if (v.abs() >= LIMIT) Outcome(emptyList(), Problem.BIG) else Outcome(render(v, vi), null)
        } catch (x: Exception) {
            if (named) return null   // a name: x1=, a2=
            return Outcome(emptyList(), (x as? CalcError)?.problem ?: Problem.FORM)
        }
    }

    /** The answers only; empty when there is none. */
    fun results(before: String, vi: Boolean): List<String> = outcome(before, vi)?.answers ?: emptyList()

    private fun render(v: BigDecimal, vi: Boolean): List<String> {
        val scale = if (v.abs() >= BigDecimal.ONE) 4 else 8
        val plain = v.setScale(scale, RoundingMode.HALF_EVEN).stripTrailingZeros().toPlainString()
        val neg = plain.startsWith("-")
        val abs = plain.removePrefix("-")
        val ip = abs.substringBefore('.')
        val fp = abs.substringAfter('.', "")
        val ds = if (vi) "," else "."
        val ts = if (vi) "." else ","
        fun join(i: String) = (if (neg) "-" else "") + i + (if (fp.isEmpty()) "" else ds + fp)
        val grouped = ip.reversed().chunked(3).joinToString(ts).reversed()
        return listOf(join(grouped), join(ip)).distinct()
    }

    /** One number token: digits with . and , marks. */
    internal fun parseNumber(t: String, vi: Boolean): BigDecimal {
        val thousands = if (vi) '.' else ','
        val seps = t.count { it == '.' || it == ',' }
        if (seps == 0) return BigDecimal(t)
        val last = t.lastIndexOfAny(charArrayOf('.', ','))
        val lc = t[last]
        if (t.contains('.') && t.contains(',')) {   // both: the last one is the decimal mark, the other groups thousands
            val g = if (lc == '.') ',' else '.'
            val ip = t.substring(0, last); val fp = t.substring(last + 1)
            require(fp.isNotEmpty() && fp.all { it.isDigit() } && groups(ip, g))
            return BigDecimal(ip.replace(g.toString(), "") + "." + fp)
        }
        if (seps > 1) {   // the same mark again and again: groups of three
            require(groups(t, lc))
            return BigDecimal(t.replace(lc.toString(), ""))
        }
        val before = t.substring(0, last); val after = t.substring(last + 1)
        require(after.isNotEmpty() && after.all { it.isDigit() })
        if (after.length == 3 && before.length in 1..3 && !before.startsWith("0") && lc == thousands) return BigDecimal(before + after)
        return BigDecimal((if (before.isEmpty()) "0" else before) + "." + after)
    }

    private fun groups(s: String, g: Char): Boolean {
        val parts = s.split(g)
        return parts.size >= 2 && parts[0].length in 1..3 && parts.drop(1).all { it.length == 3 } && parts.all { p -> p.all { it.isDigit() } }
    }

    /** + - * / ^ ( ) and %, with the usual order. "200+10%" is 200 plus 10% of 200, "200*10%" is 20. */
    private class Parser(val s: String, val vi: Boolean) {
        var p = 0
        var ops = 0

        fun parse(): BigDecimal {
            val v = expr()
            if (peek() != '\u0000') throw CalcError(Problem.FORM)
            if (ops == 0) throw CalcError(Problem.ONE_NUMBER)
            return v
        }

        fun peek(): Char {
            while (p < s.length && s[p].isWhitespace()) p++
            return if (p < s.length) s[p] else '\u0000'
        }

        fun expr(): BigDecimal {
            var left = term().first
            while (true) {
                val c = peek()
                if (c != '+' && c != '-') return left
                p++; ops++
                val (r, pct) = term()
                val rv = if (pct) left.multiply(r, MC) else r
                left = if (c == '+') left.add(rv, MC) else left.subtract(rv, MC)
            }
        }

        fun term(): Pair<BigDecimal, Boolean> {
            var (v, pct) = power()
            var only = true
            while (true) {
                val c = peek()
                if (c != '*' && c != '/') return v to (pct && only)
                p++; ops++; only = false
                val r = power().first
                if (c == '/' && r.signum() == 0) throw CalcError(Problem.DIV_ZERO)
                v = if (c == '*') v.multiply(r, MC) else v.divide(r, MC)
            }
        }

        fun power(): Pair<BigDecimal, Boolean> {
            val (b, pct) = unary()
            if (peek() != '^') return b to pct
            p++; ops++
            val n = try { power().first.intValueExact() } catch (_: ArithmeticException) { throw CalcError(Problem.FORM) }
            if (n > 64 || n < -64) throw CalcError(Problem.BIG)
            if (n < 0 && b.signum() == 0) throw CalcError(Problem.DIV_ZERO)
            val r = if (n >= 0) b.pow(n, MC) else BigDecimal.ONE.divide(b.pow(-n, MC), MC)
            return r to false
        }

        fun unary(): Pair<BigDecimal, Boolean> {
            if (peek() == '-') { p++; val (v, pct) = unary(); return v.negate() to pct }
            if (peek() == '+') { p++; return unary() }
            return atom()
        }

        fun atom(): Pair<BigDecimal, Boolean> {
            var v: BigDecimal
            if (peek() == '(') {
                p++
                v = expr()
                if (peek() != ')') throw CalcError(Problem.FORM)
                p++
            } else {
                val st = p
                while (p < s.length && (s[p].isDigit() || s[p] == '.' || s[p] == ',')) p++
                if (st == p) throw CalcError(Problem.FORM)
                v = try { parseNumber(s.substring(st, p), vi) } catch (_: Exception) { throw CalcError(Problem.NUMBER) }
            }
            var pct = false
            while (peek() == '%') { p++; ops++; v = v.divide(HUNDRED, MC); pct = true }
            return v to pct
        }
    }
}
