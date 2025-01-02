package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class LeadersInArray {
    /*
    Write a program to find all the leaders in an integer array.
    An element is leader if it is greater than all the elements to its right side. And the
    rightmost element is always a leader. For example int the array {16, 17, 4, 3, 5, 2},
    leaders are 17, 5 and 2.
    Input = [25, 10, 2, 4, 1, 3]
    Output = 25, 10, 4, 3
     */

    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 3, 5, 2};
        System.out.println("Original Array: "+ Arrays.toString(arr));

        List<Integer> leaders = findLeaders(arr);

        System.out.println("Leaders: "+ leaders);
    }

    private static List<Integer> findLeaders(int[] arr){
        List<Integer> leaders = new ArrayList<>();
        int n = arr.length;

        //Start with rightmost element, which is always leader
        int maxFromRight = arr[n-1];
        leaders.add(maxFromRight);

        //traverse array from right to left
        for (int i = n-2; i>=0; i--){
            if (arr[i] > maxFromRight){
                maxFromRight = arr[i];
                leaders.add(maxFromRight);
            }
        }

        //leaders are collected in reverse order, so reverse the list
        Collections.reverse(leaders);
        return leaders;
    }
}
