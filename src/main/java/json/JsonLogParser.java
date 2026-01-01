package json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

/*
Write java code to parse a complex nested json log file and extract specific error patterns.
 */

public class JsonLogParser {

    public static void main(String[] args) {
        String filePath = "src/main/test_data/complexJson.json";
        jsonParser(filePath);
    }

    private static void jsonParser(String filePath){
        ObjectMapper mapper = new ObjectMapper();

        try{

            File file = new File(filePath);
            if(!file.exists()){
                System.out.println("File not found: "+ filePath);
                return;
            }

            //Load JSON file
            JsonNode root = mapper.readTree(file);

            if (root.isArray()){
                for (JsonNode logEntry : root){
                    String level = logEntry.path("level").asText();

                    switch (level){
                        case "ERROR":
                            handleErrorLog(logEntry);
                            break;
                        case "INFO":
                            handleInfoLog(logEntry);
                            break;
                        case "WARN":
                            handleWarnLog(logEntry);
                            break;
                        default:
                            handleUnknownLog(logEntry);
                            break;
                    }
                }
            }
            else {
                System.out.println("Expected a JSON array at the root.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void handleErrorLog(JsonNode logEntry){
        String timestamp = logEntry.path("timestamp").asText();
        String message = logEntry.path("message").asText();

        JsonNode details = logEntry.path("details");
        JsonNode exception = details.path("exception");
        String exceptionType = exception.path("type").asText();
        String exceptionMessage = exception.path("message").asText();

        System.out.println("=== ERROR LOG ENTRY ===");
        System.out.println("Timestamp       : " + timestamp);
        System.out.println("Message         : " + message);
        System.out.println("Exception Type  : " + exceptionType);
        System.out.println("Exception Msg   : " + exceptionMessage);
        System.out.println("========================\n");
    }

private static void handleInfoLog(JsonNode logEntry) {
    String timestamp = logEntry.path("timestamp").asText();
    String message = logEntry.path("message").asText();

    System.out.println(">>> INFO LOG <<<");
    System.out.println("Timestamp: " + timestamp);
    System.out.println("Message  : " + message);
    System.out.println();
}

private static void handleWarnLog(JsonNode logEntry) {
    String timestamp = logEntry.path("timestamp").asText();
    String message = logEntry.path("message").asText();

    System.out.println(">>> WARNING LOG <<<");
    System.out.println("Timestamp: " + timestamp);
    System.out.println("Message  : " + message);
    System.out.println();
}

private static void handleUnknownLog(JsonNode logEntry) {
    String level = logEntry.path("level").asText();
    String timestamp = logEntry.path("timestamp").asText();
    String message = logEntry.path("message").asText();

    System.out.println(">>> UNKNOWN LOG LEVEL <<<");
    System.out.println("Level     : " + level);
    System.out.println("Timestamp : " + timestamp);
    System.out.println("Message   : " + message);
    System.out.println();
}
}
