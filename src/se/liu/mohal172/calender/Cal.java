package se.liu.mohal172.calender;
import java.util.ArrayList;
import java.util.List;
public class Cal
{
    public List<Appointment> appointments= new ArrayList<>();


    // Displays all appointments in the calendar.
    public void show(){
	for (Appointment element: appointments) {
	    System.out.println(element);
	}
    }

    // Books a new appointment in the calendar.
    public void book(int year, String month, int day,
		     int startHour, int startMinute, int endHour,
		     int endMinute, String subject){
	if (year <= 1970) {
	    throw new IllegalArgumentException("Year shloud be after 1970");
	}
	if (startHour < 0 || startHour > 23 || endHour < 0 || endHour > 23) {
	    throw new IllegalArgumentException("Hours must be between 0 and 23");
	}
	if (startMinute < 0 || startMinute > 59 || endMinute < 0 || endMinute > 59) {
	    throw new IllegalArgumentException("Minutes must be between 0 and 59");
	}
	int monthNumber = Month.getMonthNumber(month);
	if (monthNumber == -1) {
	    throw new IllegalArgumentException("Wrong month name");
	}
	int maxDays = Month.getMonthDays(month);
	if (day < 1 || day > maxDays) {
	    throw new IllegalArgumentException("Day is out of range for the given month");
	}
	Month m = new Month(month,monthNumber,day);
	SimpleDate date = new SimpleDate(year, m, day);
	TimePoint start = new TimePoint(startHour, startMinute);
	TimePoint end = new TimePoint(endHour, endMinute);
	TimeSpan timeSpan = new TimeSpan(start, end);
	Appointment appointment = new Appointment(subject, date, timeSpan);
	appointments.add(appointment);
    }

    public static void main(String[] args) {
	Cal calendar = new Cal();
	calendar.book(2023, "january", 1, 10, 0, 12, 0, "Möte");
	calendar.book(2023, "february", 11, 9, 0, 11, 0, "Konferens");
	calendar.book(2023, "march", 15, 13, 0, 15, 0, "Seminarium");
	calendar.book(2023, "april", 22, 14, 0, 16, 0, "Träning");
	calendar.book(2023, "may", 27, 8, 0, 10, 0, "Workshop");
	calendar.show();
    }
}