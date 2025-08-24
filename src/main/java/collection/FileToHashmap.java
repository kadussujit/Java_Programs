package collection;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class FileToHashmap {

    public static void main(String[] args) {
        String filePath = "src/main/test_data/FileToHashmap.txt";
        Map<Integer, String> lines = readLinesIntoMap(filePath);

        for(Map.Entry<Integer, String> entry : lines.entrySet()){
            System.out.println("Line "+ entry.getKey() + ": " + entry.getValue());
        }
    }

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

}
