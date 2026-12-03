import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.io.PrintWriter;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>
        Map<String, String> map = new HashMap<>();
        Scanner scan = new Scanner(System.in);
        boolean cont = true;
        boolean t = true;
        boolean n = false;
        while(t){
            System.out.println("Study Numbers (n) or Periodic elements (p) or quit (q)");
            String ans = scan.nextLine();
            if(ans.equals("n")){
                n = true;
                break;
            }
            else if(ans.equals("p")){
                n = false;
                break;
            }
            else if(ans.equals("q")){
                cont = false;
                break;
            }
        }
        // Set up file reading
        PrintWriter printer;
        String fileName;   
        if(n){
            fileName = "data/numbers.txt";
            printer = new PrintWriter("data/numbers.txt");
        }
        else{
            fileName = "data/periodic.txt";
            printer = new PrintWriter("data/periodic.txt");
        }
        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\n\\r]");  
        
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        //String keyInfo = info.next();
        //String valueInfo = info.nextLine().trim();
        //info.nextLine();
        String key ;
        String value;
    
        boolean done = !(info.hasNext());
        //replace false with the appropriate method call
        while (!done)   // Reads the key/value pairs from the file and puts them into the map   
        {
            if(!info.hasNext()){
                break;
            }
            key = info.next().trim();
            if(!info.hasNextLine()){
                break;
            }
            value = info.nextLine().trim();
            map.put(key, value);
            //Add the <key, value> pair to the map
        }

    
        
        
        while(cont){
            if(n){
                System.out.println("Enter a number (type -1 to end session)");
            }
            else{
                System.out.println("Enter atomic number of a periodic table element (type -1 to end session)");
            }
            String input = scan.nextLine();
            if(map.containsKey(input)){
                System.out.println(map.get(input));
            }
            else if(input.equals("-1")){
                cont = false;
            }
            else{
                System.out.println("No information avaliable");
            }
        }
        // Interact with user, getting keys and displaying value
        scan.close();
        info.close();
        printer.close();
    }
} 
