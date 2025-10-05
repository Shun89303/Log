package log;

import java.io.*;
import java.text.*;
import java.util.*;

public class Event implements Serializable
{
	
	String description;
	GregorianCalendar deadline;
	
	public Event(String description, int year, int month, int day) // constructor
	{
		this.description = description;
		this.deadline = new GregorianCalendar(year, month-1, day);
	}
	
	void deadlineCounter() // deadline counter method
	{
		GregorianCalendar today = new GregorianCalendar();
		
		long todayMilli = today.getTimeInMillis();
		long deadlineMilli = this.deadline.getTimeInMillis(); 
		
		long difference = deadlineMilli - todayMilli;
		long dayDifference = difference / (24 * 60 * 60 * 1000);
		
		if (dayDifference>0) 
		{
			System.out.println("You still have "+dayDifference+" days left before the deadline.\n---\n");
		}
		
		else if (dayDifference<0) 
		{
			System.out.println("You are "+Math.abs(dayDifference)+" days overdue!\n---\n");
		}
		
		else 
		{
			System.out.println("Today is the deadline!\n---\n");
		}
		
	}

	@Override
	public String toString() 
	{	
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MMM(MM)-dd hh:mm a"); 
		return "Event: " + description+", Deadline: " + sdf.format(deadline.getTime());
	}
	
}