public class Clock {
    private int hour;
    private int minute;
    private int second;

    public Clock(int hour, int minute, int second){
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }


    public void setTime(int hour, int minute, int second) {

        if (hour > 23 || minute > 59 || second > 59) {

            this.hour = 0;
            this.minute = 0;
            this.second = 0;

        } else {

            this.hour = hour;
            this.minute = minute;
            this.second = second;

        }
    }


    public void setHour(int hour){
        this.hour = hour;
    }

    public int getHour(){
        return hour;
    }

    public void setMinute(int minute){
        this.minute = minute;
    }

    public int getMinute(){
        return minute;
    }

    public void setSecond(int second){
        this.second = second;
    }

    public int getSecond(){
        return second;
    }

    public void displayTime() {
        System.out.printf("%02d:%02d:%02d%n", hour, minute, second);
    }
}
