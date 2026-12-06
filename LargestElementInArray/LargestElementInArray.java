package LargestElementInArray;
import java.util.*;
public class LargestElementInArray {
//    Brute force approach --> O(nlogn) --> for sorting.
    static int largestElementBrute(int[] arr){
        Arrays.sort(arr);
        return arr[arr.length-1];
    }
//    Optimal approach --> O(n) --> only one pass
    static int largestElementOptimal(int[] arr){
        int largest = arr[0];
        for(int i = 1; i<arr.length; i++)
            if(arr[i] > largest)
                largest = arr[i];
        return largest;
    }
    public static void main(String[] args){
        int[] myArr = {12,33,42,5,7,89,90,88,97};
        System.out.println(largestElementOptimal(myArr));
        System.out.println(largestElementBrute(myArr));
    }
}
