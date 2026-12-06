package SecondLargestElement;
import java.util.*;
public class SecondLargestElement {
//    O(NlogN+N)
    static int secondLargestElementBrute(int[] arr){
        Arrays.sort(arr);
        int largest = arr[arr.length-1];
//        System.out.println(largest);
        int sLargest = -1;
        for(int i = arr.length-2; i>0; i--)
            if(arr[i] < largest ){
                sLargest = arr[i];
                return sLargest;
            }
        return sLargest;
    }

//    O(N+N) --> Two passes

    static int secondLargestElementBetter(int[] arr){
        int largest = arr[0];
        int sLargest = -1;
        for(int i = 1; i<arr.length; i++)
            if(arr[i]>largest)
                largest = arr[i];
        for(int i = 0; i<arr.length; i++)
            if(arr[i]>sLargest && arr[i] != largest)
                sLargest = arr[i];
        return sLargest;
    }



//    O(N)
    static int

    public static void main(String[] args) {
        int[] myArr = {12,34,51,77,89,81,90};
        System.out.println(secondLargestElementBrute(myArr));
        System.out.println(secondLargestElementBetter(myArr));
    }
}
