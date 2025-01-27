package se.liu.mohal172.calender;


//TimePoint represents a specific time in hours and minutes.
public class TimePoint
{
    public int hour;
    public int minute;

    //Constructs a TimePoint object with the specified hour and minute.
    public TimePoint(final int hour, final int minute) {
	this.hour = hour;
	this.minute = minute;
    }

    public int getHour() {
	return hour;
    }

    public int getMinute() {
	return minute;
    }

    @Override public String toString() {

	return String.format("%02d:%02d",hour, minute);
    }

    public static void main(String[] args) {
	final int hour = 10;
	final int minute = 30;



	TimePoint me = new TimePoint(hour,minute);

	System.out.println(me);


    }

}
