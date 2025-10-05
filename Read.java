package log;

import java.io.*;
import java.util.*;

public class Read 
{

	public static void main(String[] args) throws IOException, ClassNotFoundException 
	{
		File file = new File("EventsInfo.txt");
		
		FileInputStream fis = new FileInputStream(file);
		ObjectInputStream ois = new ObjectInputStream(fis);
		List<Event> a = (ArrayList<Event>) ois.readObject();
		//System.out.println(a);
		Date today = new Date(); 
		//System.out.println(today);
		for (Event e: a) 
		{
			System.out.println(e);
			e.deadlineCounter();
		}
		
		ois.close();
		

	}

}
