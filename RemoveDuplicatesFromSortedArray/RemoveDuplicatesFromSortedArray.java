package RemoveDuplicatesFromSortedArray;
import java.util.*;
public class RemoveDuplicatesFromSortedArray {
    static int removeDuplicatesFromSortedArrayBrute(int[] arr){
        Set<Integer> s = new HashSet<>();
        for(int i = 0; i<arr.length; i++){
            s.add(arr[i]);
        }
        int index = 0;
        for(int i : s){
            arr[index] = i;
            index++;
        }
         return index;
    }
    public static void main(String[] args){
        int[] myArr = {1,1,2,2,2,3,3};
        System.out.println(removeDuplicatesFromSortedArrayBrute(myArr));
    }
}
