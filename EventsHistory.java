package log;

import java.io.*;
import java.util.*;

public class EventsHistory 
{	
	Event createEvent(String description, int year, int month, int day) // create event object
	{
		return new Event(description, year, month, day);
	}
	
	void addedEvent() // display event added message
	{ 
		System.out.println("Event added.\n-----\n");
	}

		public static void main(String[] args) throws IOException // main
		{
			Scanner input = new Scanner(System.in); // scanner
			File file = new File("EventsInfo.txt"); // file
			List<Event> events = new ArrayList<>(); // array list
			EventsHistory eh = new EventsHistory(); // events history object
			
			while (true) // loop
			{
				System.out.println("Enter event desc:"); // ask string
					String eD = input.nextLine();
				
				System.out.println("Enter deadline year:"); // year
					int year = input.nextInt();
					
				System.out.println("Enter deadline month (1-12):"); // month
					int month = input.nextInt();
					
				System.out.println("Enter deadline day:"); // day
					int day = input.nextInt();
				input.nextLine();
				
				events.add( eh.createEvent(eD, year, month, day) ); // create object, add to list
				eh.addedEvent();
				
				System.out.println("Wanna add another event?\n(yes/no)\n-----\n"); // re-loop question
					String answer = input.nextLine();
				if (answer.equalsIgnoreCase("yes")) 
				{
					continue;
				}
				else 
				{
					break;
				}
			}
			
			System.out.println("All Events\n");
			for (Event e: events) // print all events
			{
				System.out.println(e);
				e.deadlineCounter();
			}
			System.out.println("\n-----\n");
			
			FileOutputStream fos = new FileOutputStream(file);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(events); // insert into file
			oos.close(); // stream close
			
			input.close(); // scanner close
		}

}
