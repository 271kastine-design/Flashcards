import java.io.*;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>
        Map<String, String> map = new HashMap<>();
        
        // Set up file reading   
        String fileName = "periodic.txt";
        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\n\\r]");  
        
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String keyInfo = info.next();
        String valueInfo = info.nextLine().trim();
        info.nextLine();
        String key;
        String value;
    
        boolean done = !(info.hasNext());
        //replace false with the appropriate method call
        while (!done)   // Reads the key/value pairs from the file and puts them into the map   
        {
            key = info.next().trim();
            value = info.nextLine().trim();
            map.put(key, value);
            //Add the <key, value> pair to the map
        }

        Scanner scan = new Scanner(System.in);
        // Interact with user, getting keys and displaying value
        
    }
    
} 
