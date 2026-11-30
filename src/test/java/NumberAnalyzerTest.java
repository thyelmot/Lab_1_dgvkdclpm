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
}
