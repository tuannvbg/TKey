package app.vikey

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/** Every language has every string of the English file, with the same %1$s / %1$d placeholders. */
class LocaleStringsTests {
    private val res: File = listOf("src/main/res", "app/src/main/res", "Android/app/src/main/res").map { File(it) }.first { it.isDirectory }
    private val entry = Regex("<string name=\"([^\"]+)\"[^>]*>(.*?)</string>", RegexOption.DOT_MATCHES_ALL)
    private val placeholder = Regex("%\\d+\\$[sd]")
    private val onlyInDefault = setOf("app_name", "ime_name")

    private fun load(dir: String): Map<String, String> =
        entry.findAll(File(res, "$dir/strings.xml").readText()).associate { it.groupValues[1] to it.groupValues[2] }

    private val english = load("values")
    private val languages = res.listFiles { f -> f.isDirectory && f.name.startsWith("values-") && File(f, "strings.xml").exists() }!!.map { it.name }.sorted()

    @Test fun thereAreTranslations() = assertTrue(languages.size >= 2)

    @Test fun everyLanguageHasEveryString() {
        for (lang in languages) {
            val missing = english.keys - onlyInDefault - load(lang).keys
            assertTrue("$lang is missing: $missing", missing.isEmpty())
        }
    }

    @Test fun noLanguageHasStrayStrings() {
        for (lang in languages) {
            val extra = load(lang).keys - english.keys
            assertTrue("$lang has strings the English file does not: $extra", extra.isEmpty())
        }
    }

    @Test fun placeholdersMatchEnglish() {
        for (lang in languages) {
            for ((k, v) in load(lang)) {
                val want = placeholder.findAll(english[k] ?: continue).map { it.value }.sorted().toList()
                assertEquals("$lang / $k", want, placeholder.findAll(v).map { it.value }.sorted().toList())
            }
        }
    }
}
