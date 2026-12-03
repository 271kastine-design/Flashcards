import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        Scanner start = new Scanner(System.in);
        boolean cont = true;
        while(cont){
            String ans;
            do{
                System.out.println("Welcome to the main menu!");
                System.out.println("Type (p) for practice and type (q) for quiz");
                System.out.println("If you'd like to quit type (done)");

                ans = start.nextLine();
                if(!ans.equals("p") && !ans.equals("q") && !ans.equals("done")){
                    System.out.println("Invalid response! Please type p, q, or done.");
                }
            }while(!ans.equals("p") && !ans.equals("q") && !ans.equals("done"));

            if(ans.equals("done")){
                cont = false;
            }else if(ans.equals("p")){

            }else if(ans.equals("q")){

            }
        }
        //here
    }
    public void Option1(){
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
        String fileName;   
        if(n){
            fileName = "data/numbers.txt";
        }
        else{
            fileName = "data/periodic.txt";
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
                System.out.println("Would you like to add flashcard? (type y for yes type other for no)");
                String ans = scan.nextLine();
                if(ans.equals("y")){
                    System.out.println("Enter the meaning for " + input + ":");
                    String meaning = scan.nextLine().trim();
                    appendFlashcard(fileName, input, meaning);
                    map.put(input, meaning);
                    System.out.println("Flashcard saved.");
                }

            }
        }
        // Interact with user, getting keys and displaying value
        scan.close();
        info.close();
    }
    //CoPilot assisted this part of code
    private static void appendFlashcard(String fileName, String key, String value) throws IOException
    {
        Path path = Paths.get(fileName);
        if(Files.exists(path) && Files.size(path) > 0){
            byte[] contents = Files.readAllBytes(path);
            byte lastByte = contents[contents.length - 1];
            if(lastByte != '\n' && lastByte != '\r'){
                Files.write(path, System.lineSeparator().getBytes(StandardCharsets.UTF_8), StandardOpenOption.APPEND);
            }
        }

        try(BufferedWriter writer = Files.newBufferedWriter(
                path, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND)){
            writer.write(key);
            writer.write("#");
            writer.write(value);
            writer.newLine();
        }
    }
} 
