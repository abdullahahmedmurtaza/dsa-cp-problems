package RemoveDuplicatesFromSortedArray;
import java.util.*;
public class RemoveDuplicatesFromSortedArray {
//    O(nlogn+n) --> nlogn for traversing and inserting, n for traversing over the set.
//    Why n for traversing? because in the worst case all elements might be unique and all of them might need to be added to the set.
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
//    O(n) --> One pass, two pointers.

//    Remember : The original array is modified so pass another one (a copy) to test the optimal approach, and get correct results.
    static int removeDuplicatesFromSortedArrayOptimal(int[] arr){
        int i = 0;
        for(int j = 1 ; j < arr.length; j++){
            if(arr[i] != arr[j]){
                arr[i+1] = arr[j];
                i++;
            }
        }
        return i+1;
    }
    public static void main(String[] args){
        int[] myArr = {1,1,2,2,2,3,3};
        int[] myArr2 = {1,1,2,2,2,3,3};
        System.out.println(removeDuplicatesFromSortedArrayBrute(myArr));
        System.out.println(removeDuplicatesFromSortedArrayOptimal(myArr2));
    }
}
