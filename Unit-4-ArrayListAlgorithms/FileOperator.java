import java.util.ArrayList; 
import java.util.Scanner; 
import java.io.*; 

public class FileOperator {
    private static File myFile; 
    private static Scanner fileReader; 

    public static ArrayList<String> getStringData(String filename) {
        ArrayList<String> list = new ArrayList<>(); 
        try {
            myFile = new File(filename);
            fileReader = new Scanner(myFile);
            while (fileReader.hasNextLine()){
                list.add(fileReader.nextLine()); 
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list; 
    }
}
