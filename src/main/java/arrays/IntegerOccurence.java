package arrays;

import java.util.HashMap;
import java.util.Map;

public class IntegerOccurence {

    public static void main(String[] args) {
        int[] array = new int[] {0, 5, 3, 0, 1, 8, 6, 1, 4};

        integerOccurenceByMap(array);
    }

    public static void integerOccurenceByMap(int[] arr){
        Map<Integer, Integer> map = new HashMap<>();

        for (int num: arr){
            if (map.containsKey(num)){
                map.put(num, map.get(num)+1);
            }
            else {
                map.put(num, 1);
            }
        }

        for (Map.Entry<Integer, Integer> entry: map.entrySet()){
            System.out.println(entry.getKey()+" : "+ entry.getValue());
        }

    }

}
