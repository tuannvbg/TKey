package app.vikey.ime

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CalcTests {
    private fun vi(s: String) = Calc.results(s, true)
    private fun en(s: String) = Calc.results(s, false)

    @Test fun theExampleFromTheRoadmap() {
        assertEquals(listOf("475.000", "475000"), vi("150000*3+25000="))
        assertEquals(listOf("475,000", "475000"), en("150000*3+25000="))
    }
    @Test fun wordsBeforeTheSumAreLeftAlone() {
        assertEquals(listOf("475.000", "475000"), vi("giá 150000*3+25000="))
    }
    @Test fun smallAnswersHaveOneForm() {
        assertEquals(listOf("4"), vi("2+2="))
        assertEquals(listOf("20"), vi("(2+3)*4="))
    }
    @Test fun decimalMarkFollowsTheLanguage() {
        assertEquals(listOf("2,5"), vi("10/4="))
        assertEquals(listOf("2.5"), en("10/4="))
        assertEquals(listOf("0.3"), en("0.1+0.2="))
    }
    @Test fun aSingleMarkWithThreeDigitsIsThousandsOnlyInItsLanguage() {
        assertEquals(listOf("450.000", "450000"), vi("150.000*3="))
        assertEquals(listOf("7"), vi("3.5*2="))
        assertEquals(listOf("3"), vi("1,5*2="))
    }
    @Test fun percent() {
        assertEquals(listOf("220"), vi("200+10%="))
        assertEquals(listOf("20"), vi("200*10%="))
    }
    @Test fun powerAndTimesSign() {
        assertEquals(listOf("1.024", "1024"), vi("2^10="))
        assertEquals(listOf("20"), vi("5x4="))
        assertEquals(listOf("20"), vi("5×4="))
    }
    @Test fun notASumGivesNothing() {
        assertTrue(vi("5=").isEmpty())
        assertTrue(vi("-5=").isEmpty())
        assertTrue(vi("abc=").isEmpty())
        assertTrue(vi("ax4=").isEmpty())
        assertTrue(vi("1+=").isEmpty())
        assertTrue(vi("1/0=").isEmpty())
        assertTrue(vi("2+2").isEmpty())
    }
    @Test fun longDivisionKeepsFourDecimals() {
        assertEquals(listOf("33.333,3333", "33333,3333"), vi("100000/3="))
    }

    private fun problem(s: String, vi: Boolean = true) = Calc.outcome(s, vi)?.problem
    @Test fun oneNumberIsNotASum() {
        assertEquals(Calc.Problem.ONE_NUMBER, problem("5="))
        assertEquals(Calc.Problem.ONE_NUMBER, problem("giá 5="))
    }
    @Test fun anUnfinishedSumIsNotValid() {
        assertEquals(Calc.Problem.FORM, problem("1+="))
        assertEquals(Calc.Problem.FORM, problem("(2+3="))
        assertEquals(Calc.Problem.FORM, problem("2^0.5="))
    }
    @Test fun divisionByZero() {
        assertEquals(Calc.Problem.DIV_ZERO, problem("1/0="))
        assertEquals(Calc.Problem.DIV_ZERO, problem("5/(3-3)="))
    }
    @Test fun aBadNumber() {
        assertEquals(Calc.Problem.NUMBER, problem("1.2.3+4="))
        assertEquals(Calc.Problem.NUMBER, problem("1,2,3+4="))
    }
    @Test fun anAnswerTooBig() {
        assertEquals(Calc.Problem.BIG, problem("999999999999*999999999999="))
        assertEquals(Calc.Problem.BIG, problem("2^100="))
    }
    @Test fun nothingToSayWithoutDigitsOrForANameBeforeTheEquals() {
        assertEquals(null, problem("abc="))
        assertEquals(null, problem("a=")); assertEquals(null, problem("x1="))
        assertEquals(null, problem("a==")); assertEquals(null, problem("x<="))
    }
    @Test fun anAnswerHasNoProblem() {
        assertEquals(null, problem("2+2="))
        assertEquals(listOf("4"), Calc.outcome("2+2=", true)!!.answers)
    }
}
