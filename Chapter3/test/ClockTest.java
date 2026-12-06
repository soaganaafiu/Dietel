
public class ClockTest {

    public static void main(String[] args) {

        Clock clock = new Clock(14, 30, 45);

        System.out.print("Original Time: ");
        clock.displayTime();

        System.out.println("Hour: " + clock.getHour());
        System.out.println("Minute: " + clock.getMinute());
        System.out.println("Second: " + clock.getSecond());

        clock.setTime(25, 40, 50);

        System.out.print("After setting invalid time: ");
        clock.displayTime();

        clock.setTime(10, 25, 35);

        System.out.print("After setting valid time: ");
        clock.displayTime();
    }
}
