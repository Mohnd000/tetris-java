package se.liu.mohal172.calender;

public class Appointment
{
    public String subject;
    public SimpleDate date;
    public TimeSpan timeSpan;

    //Constructs an Appointment object with the specified subject, date, and time span.
    public Appointment(final String subject, final SimpleDate date, final TimeSpan timeSpan) {
	this.subject = subject;
	this.date = date;
	this.timeSpan = timeSpan;
    }

    // Returns the subject of the appointment.
    public String getSubject() {
	return subject;
    }

    // Returns the date of the appointment.
    public SimpleDate getDate() {
	return date;
    }

    // Returns the time span of the appointment.
    public TimeSpan getTimeSpan() {
	return timeSpan;
    }

   // Returns a string representation of the Appointment object.
    @Override public String toString() {
	return "Appointment{" + "subject='" + subject + '\'' + ", date=" + date + ", timeSpan=" + timeSpan + '}';
    }

}
