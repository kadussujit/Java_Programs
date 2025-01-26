package collection;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class ConvertListToArrayList {
    //Write Java program to convert list to arraylist
    public static void main(String[] args) {
        List<String> list = List.of("Orange","Banana","Mango");

        System.out.println(usingConstructor(list));

        System.out.println(usingAddAllMethod(list));
    }

    //Using ArrayList constructor
    private static ArrayList<String> usingConstructor(List<String> list){
        ArrayList<String> arrayList = new ArrayList<>(list);
        return arrayList;
    }

    //Using addAll() method
    private static ArrayList<String> usingAddAllMethod(List<String> list){
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.addAll(list);
        return arrayList;
    }

    /*
    To convert ArrayList to List
    In Java, ArrayList is already a subtype of List (since ArrayList implements the List Interface).
    Therefore, no explicit conversion is needed when you want to use an ArrayList as a List.
    Example:
    ArrayList<String> arrayList = new ArrayList<>();
    arrayList.add("Apple");
    arrayList.add("Banana");
    arrayList.add("Cherry");

    List<String> list = arrayList;
    System.out.println(list);
     */
}
