import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class FlashCard
{
    private static final Scanner INPUT = new Scanner(System.in);

    public static void main(String[] args) throws IOException 
    {
        FlashCard f = new FlashCard();
        boolean cont = true;
        while(cont){
            String ans;
            do{
                System.out.println("Welcome to the main menu!");
                System.out.println("Type (p) for practice and type (q) for quiz");
                System.out.println("If you'd like to quit type (done)");

                ans = INPUT.nextLine();
                if(!ans.equals("p") && !ans.equals("q") && !ans.equals("done")){
                    System.out.println("Invalid response! Please type p, q, or done.");
                }
            }while(!ans.equals("p") && !ans.equals("q") && !ans.equals("done"));

            if(ans.equals("done")){
                cont = false;
            }else if(ans.equals("p")){
                f.Option1();
            }else if(ans.equals("q")){
                f.Option2();
            }
        }
        //here
    }
    public void Option1() throws IOException{
        // Create your map, you can assume it will always be <String, String>
        Map<String, String> map = new HashMap<>();
        Scanner scan = INPUT;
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
        info.close();
    }
    public void Option2() throws IOException{
        Map<String, String> map = new HashMap<>();
        Scanner scan = INPUT;
        boolean n;
        while(true){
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
                return;
            }else{
                System.out.println("Please type n, p, or q.");
            }
        }

        String fileName;
        if(n){
            fileName = "data/numbers.txt";
        }else{
            fileName = "data/periodic.txt";
        }
        List<String> lines = Files.readAllLines(Paths.get(fileName), StandardCharsets.UTF_8);
        // The first line describes the columns; the remaining lines are cards.
        for(int i = 1; i < lines.size(); i++){
            String[] parts = lines.get(i).split("#", 2);
            if(parts.length == 2 && !parts[0].trim().isEmpty()){
                map.put(parts[0].trim(), parts[1].trim());
            }
        }

        List<String> questions = new ArrayList<>(map.keySet());
        Collections.shuffle(questions);
        int questionCount = Math.min(10, questions.size());
        if(questionCount == 0){
            System.out.println("There are no flashcards available for this quiz.");
            return;
        }

        int correct = 0;
        int incorrect = 0;
        for(int i = 0; i < questionCount; i++){
            String key = questions.get(i);
            System.out.println("What is the answer for " + key + "?");
            String answer = scan.nextLine().trim();
            if(answer.equalsIgnoreCase(map.get(key))){
                correct++;
                System.out.println("Correct!");
            }else{
                incorrect++;
                System.out.println("Incorrect. The correct answer is " + map.get(key) + ".");
            }
        }
        System.out.println("Quiz complete! Correct: " + correct + ", incorrect: " + incorrect + ".");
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
