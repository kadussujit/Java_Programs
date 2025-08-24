package collection;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class FileToHashmap {

    public static void main(String[] args) {
        String filePath = "src/main/test_data/FileToHashmap.txt";
        Map<Integer, String> lines = readLinesIntoMap(filePath);

        System.out.println("=== Using BufferedReader into Map ===");
        for(Map.Entry<Integer, String> entry : lines.entrySet()){
            System.out.println("Line "+ entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\n=== Using Files.readAllLines() into List ===");
        List<String> listLines = readLinesIntoList(filePath);
        int lineNumber = 1;
        for (String line : listLines) {
            System.out.println("Line " + lineNumber++ + ": " + line);
        }

        System.out.println("\n=== Using Scanner ===");
        readLinesUsingScanner(filePath);
    }

    // ✅ Method 1: Using BufferedReader and Map
    private static Map<Integer, String> readLinesIntoMap(String filePath){
        Map<Integer, String> linesMap = new HashMap<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            String line;
            int lineNumber = 1;

            while((line = reader.readLine()) != null){
                linesMap.put(lineNumber, line);
                lineNumber++;
            }
        }
        catch (IOException e){
            e.printStackTrace();
        }
        return linesMap;
    }

    // ✅ Method 2: Using Files.readAllLines() and List
    private static List<String> readLinesIntoList(String filePath){
        try{
            return Files.readAllLines(Paths.get(filePath));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // ✅ Method 3: Using Scanner
    private static void readLinesUsingScanner(String filePath){
        try {
            Scanner sc = new Scanner(new File(filePath));
            int lineNumber = 1;

            while (sc.hasNextLine()){
                String line = sc.nextLine();
                System.out.println("Line " + lineNumber++ + ": " + line);
            }
            sc.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

}
