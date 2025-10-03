package log;

import java.io.*;
import java.util.*;

public class Event implements Serializable{
	private String description;
    private Date timestamp;
    
    public Event(String description) {
        this.description = description;
        this.timestamp = new Date(); // capture current time
    }
    
    public String getDescription() {
        return description;
    }
    
    public Date getTimestamp() {
        return timestamp;
    }
    
    @Override
    public String toString() {
        return "Event: " + description + " | Time: " + timestamp;
    }
}
