package se.liu.mohal172.calender;


//TimeSpan represents a time interval between two time points.
public class TimeSpan
{

    public TimePoint start;
    public TimePoint end;


    //Constructs a TimeSpan object with the specified start and end time points.
    public TimeSpan(final TimePoint start, final TimePoint end) {
	this.start = start;
	this.end = end;
    }

    public TimePoint getStart() {
	return start;
    }

    public TimePoint getEnd() {
	return end;
    }

    @Override public String toString() {
	return start + " - " + end;
    }

    public static void main(String[] args) {
	final int hour = 10;
	final int minute = 30;

	final int hour1 = 11;
	final int minute1 = 30;



	final TimePoint start = new TimePoint(hour,minute);
	final TimePoint end = new TimePoint(hour1,minute1);

	final TimeSpan me = new TimeSpan(start,end);

	System.out.println(me);


    }
}
