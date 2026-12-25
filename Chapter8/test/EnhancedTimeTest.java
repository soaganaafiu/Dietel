import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EnhancedTimeTest {

    @Test
    public void testThatTheDefaultTimeIsZero() {

        EnhancedTime2 time = new EnhancedTime2();

        assertEquals(0, time.getHour());
        assertEquals(0, time.getMinute());
        assertEquals(0, time.getSecond());
    }

    @Test
    public void testThatHourCanBeInitialized() {

        EnhancedTime2 time = new EnhancedTime2(10);

        assertEquals(10, time.getHour());
        assertEquals(0, time.getMinute());
        assertEquals(0, time.getSecond());
    }

    @Test
    public void testThatHourAndMinuteCanBeInitialized() {

        EnhancedTime2 time = new EnhancedTime2(10, 30);

        assertEquals(10, time.getHour());
        assertEquals(30, time.getMinute());
        assertEquals(0, time.getSecond());
    }

    @Test
    public void testThatHourMinuteAndSecondCanBeInitialized() {

        EnhancedTime2 time = new EnhancedTime2(10, 30, 45);

        assertEquals(10, time.getHour());
        assertEquals(30, time.getMinute());
        assertEquals(45, time.getSecond());
    }

    @Test
    public void testThatTickIncrementsSecond() {

        EnhancedTime2 time = new EnhancedTime2(10, 30, 20);

        time.incrementSecond();

        assertEquals(10, time.getHour());
        assertEquals(30, time.getMinute());
        assertEquals(21, time.getSecond());
    }

    @Test
    public void testThatTickMovesIntoNextMinute() {

        EnhancedTime2 time = new EnhancedTime2(10, 30, 59);

        time.incrementSecond();

        assertEquals(10, time.getHour());
        assertEquals(31, time.getMinute());
        assertEquals(0, time.getSecond());
    }

    @Test
    public void testThatTickMovesIntoNextHour() {

        EnhancedTime2 time = new EnhancedTime2(10, 59, 59);

        time.incrementSecond();

        assertEquals(11, time.getHour());
        assertEquals(0, time.getMinute());
        assertEquals(0, time.getSecond());
    }

    @Test
    public void testThatTickMovesIntoNextDay() {

        EnhancedTime2 time = new EnhancedTime2(23, 59, 59);

        time.incrementSecond();

        assertEquals(0, time.getHour());
        assertEquals(0, time.getMinute());
        assertEquals(0, time.getSecond());
    }

    @Test
    public void testThatIncrementMinuteWorks() {

        EnhancedTime2 time = new EnhancedTime2(10, 30, 15);

        time.incrementMinute();

        assertEquals(10, time.getHour());
        assertEquals(31, time.getMinute());
        assertEquals(15, time.getSecond());
    }

    @Test
    public void testThatIncrementMinuteMovesIntoNextHour() {

        EnhancedTime2 time = new EnhancedTime2(10, 59, 15);

        time.incrementMinute();

        assertEquals(11, time.getHour());
        assertEquals(0, time.getMinute());
        assertEquals(15, time.getSecond());
    }

    @Test
    public void testThatIncrementHourWorks() {

        EnhancedTime2 time = new EnhancedTime2(10, 30, 15);

        time.incrementHour();

        assertEquals(11, time.getHour());
        assertEquals(30, time.getMinute());
        assertEquals(15, time.getSecond());
    }

    @Test
    public void testThatIncrementHourMovesIntoNextDay() {

        EnhancedTime2 time = new EnhancedTime2(23, 30, 15);

        time.incrementHour();

        assertEquals(0, time.getHour());
        assertEquals(30, time.getMinute());
        assertEquals(15, time.getSecond());
    }
}