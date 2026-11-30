
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class NumberAnalyzerTest {

    @Test
    void testCountPositive() {
        NumberAnalyzer analyzer = new NumberAnalyzer();

        assertEquals(2, analyzer.countPositive(5, 3));
        assertEquals(0, analyzer.countPositive(-5, -3));
    }
}
