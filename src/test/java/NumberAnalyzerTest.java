import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NumberAnalyzerTest {

    @Test
    void countsBothPositiveNumbers() {
        assertEquals(2, NumberAnalyzer.countPositive(5, 3));
    }

    @Test
    void ignoresNegativeNumbers() {
        assertEquals(0, NumberAnalyzer.countPositive(-5, -3));
    }

    @Test
    void countsOnlyTheFirstNumber() {
        assertEquals(1, NumberAnalyzer.countPositive(5, 0));
    }

    @Test
    void countsOnlyTheSecondNumber() {
        assertEquals(1, NumberAnalyzer.countPositive(0, 3));
    }
}
