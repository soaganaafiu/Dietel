import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DateTest {

    @Test
    public void testThatDateCanBeCreated() {
        Date date = new Date(12, 25, 2024);

        assertEquals("12/25/2024", date.toString());
    }

    @Test
    public void testThatInvalidMonthThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Date(13, 10, 2024);
        });
    }

    @Test
    public void testThatInvalidDayThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Date(1, 32, 2024);
        });
    }

    @Test
    public void testThatFebruary29IsValidInLeapYear() {
        Date date = new Date(2, 29, 2024);

        assertEquals("2/29/2024", date.toString());
    }

    @Test
    public void testThatFebruary29IsInvalidInNonLeapYear() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Date(2, 29, 2023);
        });
    }

    @Test
    public void testThatNextDayIncreasesDay() {
        Date date = new Date(1, 1, 2024);

        date.nextDay();

        assertEquals("1/2/2024", date.toString());
    }

    @Test
    public void testThatNextDayMovesToNextMonth() {
        Date date = new Date(1, 31, 2024);

        date.nextDay();

        assertEquals("2/1/2024", date.toString());
    }

    @Test
    public void testThatNextDayMovesToNextYear() {
        Date date = new Date(12, 31, 2024);

        date.nextDay();

        assertEquals("1/1/2025", date.toString());
    }

    @Test
    public void testThatNextDayHandlesLeapYear() {
        Date date = new Date(2, 28, 2024);

        date.nextDay();

        assertEquals("2/29/2024", date.toString());
    }

    @Test
    public void testThatNextDayHandlesNonLeapYear() {
        Date date = new Date(2, 28, 2023);

        date.nextDay();

        assertEquals("3/1/2023", date.toString());
    }

    @Test
    public void testThatNextDayMovesFromFebruary29ToMarch1() {
        Date date = new Date(2, 29, 2024);

        date.nextDay();

        assertEquals("3/1/2024", date.toString());
    }
}
