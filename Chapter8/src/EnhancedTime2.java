public class EnhancedTime2 {

    private int hour;
    private int minute;
    private int seconds;

    public EnhancedTime2(){

        this(0, 0, 0);
    }

    public EnhancedTime2(int hour){

        this(hour, 0, 0);
    }

    public EnhancedTime2(int hour, int minute){

        this(hour, minute, 0);
    }

    public EnhancedTime2(int hour, int minute, int seconds){
        if(hour < 0 || hour >= 24){
            throw new IllegalArgumentException("hour must be 0-23");
        }
        if(minute < 0 || minute >= 60){
            throw new IllegalArgumentException("minute must be 0-59");
        }
        if(seconds < 0 || seconds >= 60){
            throw new IllegalArgumentException("second must be 0-59");
        }

        this.hour = hour;
        this.minute = minute;
        this.seconds = seconds;
    }

    public void incrementSecond(){

        seconds++;
        if(seconds == 60){
            seconds = 0;
            incrementMinute();
        }
    }

    public void incrementMinute(){
        minute++;
        if(minute == 60){
            minute = 0;
            incrementHour();
        }
    }

    public void incrementHour() {
        hour++;
        if(hour == 24){
            hour = 0;
        }
    }

    public int getHour() {
        return hour;
    }

    public int getMinute() {
        return minute;
    }

    public int getSecond() {
        return seconds;
    }

    public String toUniversalString() {

        return String.format("%02d:%02d:%02d", hour, minute, seconds);
    }

    @Override
    public String toString() {

        return String.format("%02d:%02d:%02d", hour, minute, seconds);

    }
}
