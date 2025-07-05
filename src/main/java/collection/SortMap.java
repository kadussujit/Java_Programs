package collection;

import java.util.*;

public class SortMap {

    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("John", 30);
        map.put("Alice", 25);
        map.put("Bob", 20);
        map.put("Dave", 35);

        System.out.println("Original Map: "+map);
        System.out.println("Sorted Map By Keys: "+sortByKeys(map));
        System.out.println("Sorted Map By Values: "+sortByValues(map));
        System.out.println("Sorted Map in Descending Order by Keys: "+sortMapDescendingByKeys(map));
        System.out.println("Sorted Map in Descending Order by Values: "+sortMapDescendingByValues(map));
    }

    /*
    You are given a Map where the keys are strings and the values are integers.
    Your task is to write a Java program that sorts the map based on its keys in ascending order.
    The program should output the map before and after sorting by keys.
     */
    private static Map<String, Integer> sortByKeys(Map<String, Integer> map){
        Map<String, Integer> sortedMap = new TreeMap<>(map);
        return sortedMap;
        /*
        Above two line code can be written in 1 line as follows
        return new TreeMap<>(map);
         */
    }

    /*
    You are given a Map where the keys are strings and the values are integers.
    Your task is to write a Java program that sorts the map based on its values in ascending order.
    The program should output the map before and after sorting by values.
     */
    private static Map<String, Integer> sortByValues(Map<String, Integer> map){
        //convert map entry set into a list
        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(map.entrySet());

        //Sorting the list by values using a custom operator
        entryList.sort(Map.Entry.comparingByValue());

        //Creating a LinkedHashMap to preserve the order after sorting
        Map<String, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry: entryList){
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        return sortedMap;
    }

    /*
    You are given a Map where the keys are strings and the values are integers.
    Your task is to write a Java program that sorts the map based on its keys in descending order.
    The program should output the map before and after sorting by keys.
     */
    private static Map<String, Integer> sortMapDescendingByKeys(Map<String, Integer> map){
        Map<String, Integer> sortedMap = new TreeMap<>(Collections.reverseOrder());
        sortedMap.putAll(map);
        return sortedMap;
    }

    /*
    You are given a Map where the keys are strings and the values are integers.
    Your task is to write a Java program that sorts the map based on its values in descending order.
    The program should output the map before and after sorting by values.
     */
    private static Map<String, Integer> sortMapDescendingByValues(Map<String, Integer> map){
        // Convert map to a list of entries
        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(map.entrySet());

        // Sort the list by values in descending order using a simple loop
        for (int i = 0; i<entryList.size()-1; i++){
            for (int j=i+1; j<entryList.size(); j++){
                if (entryList.get(i).getValue() < entryList.get(j).getValue()){
                    Map.Entry<String, Integer> temp = entryList.get(i);
                    entryList.set(i, entryList.get(j));
                    entryList.set(j, temp);
                }
            }
        }

        //Create a LinkedHashMap to preserve order
        Map<String, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry: entryList){
            sortedMap.put(entry.getKey(), entry.getValue());
        }

        return sortedMap;
    }
}
