package log;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.*;

public class EventsHistory 
{
	private static ArrayList<Event> events = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    // Create a new event
    private static void createEvent() 
    {
        System.out.print("Enter a short description for your event: ");
        String desc = scanner.nextLine();

        Event event = new Event(desc);
        events.add(event);

        System.out.println("✅ Event created: " + event);
    }
    
    // Wait random time
    private static void waitRandom() throws InterruptedException 
    {
        int waitTime = (int)(Math.random() * 1000 + 2000); // 2000–3000 ms
        System.out.println("⏳ System will wait for " + waitTime + " milliseconds...");
        Thread.sleep(waitTime);
    }
    
    // Save all events to a file
    private static void saveEventsToFile() 
    {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("events_history.dat"))) {
            out.writeObject(events);
            System.out.println("📁 Events saved to events_history.dat");
        } catch (IOException e) {
            System.out.println("⚠️ Error saving events: " + e.getMessage());
        }
    }
    
	public static void main(String[] args) throws InterruptedException {
		System.out.println("=== Welcome to EventsHistory ===");
		
		boolean keepRunning = true;
		
		while (keepRunning) 
		{
            createEvent();

            System.out.print("Do you want to create another event? (yes/no): ");
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("yes")) 
            {
                waitRandom();
            } else 
            {
                keepRunning = false;
            }
        }
		
		System.out.println("\n📜 All events you created in this session:");
		int count = 1;
		for (Event event : events) 
		{
		    // Format the date nicely
		    String formattedDate = String.format("%1$tY-%1$tm-%1$td %1$tH:%1$tM:%1$tS", event.getTimestamp());
		    System.out.println(count + ". Event: " + event.getDescription() + " | Time: " + formattedDate);
		    count++;
		}

        saveEventsToFile();
        System.out.println("All events saved. Goodbye!");

	}

}
