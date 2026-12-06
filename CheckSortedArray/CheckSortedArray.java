package CheckSortedArray;

public class CheckSortedArray {
    static boolean checkSortedArray(int [] arr){
        for(int i = 1; i<arr.length; i++){
            if(arr[i] >= arr[i-1]){}
            else return false;
        }
        return true;
    }
}
