package se.liu.mohal172.calender;



// SimpleDate represents a date in a calendar.
public class SimpleDate
{
    public int year;
    public Month month;
    public int day;

    //Constructs a SimpleDate object with the specified year, month, and day.
    public SimpleDate(final int year, final Month month, final int day) {
	this.year = year;
	this.month = month;
	this.day = day;
    }

    @Override public String toString() {

	return String.format("%s/%02d/%02d",year,month.getNumber(),day);
    }
    public static void main(String[] args) {
	final int year = 2000;
	final Month month = new Month("april",4,1);
	final int day = 1;



	SimpleDate me = new SimpleDate(year,month,day);

	System.out.println(me);


    }
}
