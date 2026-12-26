import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ComplexTest {

    @Test
    public void testThatTwoComplexNumbersCanBeAdded() {
        Complex first = new Complex(5, 3);
        Complex second = new Complex(2, 4);

        Complex result = first.addition(second);

        assertEquals("7.0 + 7.0i", result.toString());
    }

    @Test
    public void testThatTwoComplexNumbersCanBeSubtracted() {
        Complex first = new Complex(8, 6);
        Complex second = new Complex(3, 2);

        Complex result = first.subtraction(second);

        assertEquals("5.0 + 4.0i", result.toString());
    }

    @Test
    public void testThatSubtractionCanProduceNegativeNumbers() {
        Complex first = new Complex(3, 2);
        Complex second = new Complex(7, 6);

        Complex result = first.subtraction(second);

        assertEquals("-4.0 - 4.0i", result.toString());
    }

    @Test
    public void testThatAdditionWorksWithDecimalNumbers() {
        Complex first = new Complex(5.5, 3.5);
        Complex second = new Complex(2.5, 4.5);

        Complex result = first.addition(second);

        assertEquals("8.0 + 8.0i", result.toString());
    }
}