package RotateArrayByKPlaces;

public class RotateArrayByKPlaces {
    static void rotateArrayByKPlacesBrute(int[] arr, int k){
        k %= arr.length;
        int [] temp = new int[k];
        for(int i = 0; i < k; i++)
            temp[i] = arr[i];
        for(int i = k; i < arr.length; i++)
            arr[i-k] = arr[i];
        for(int i = arr.length - k; i < arr.length; i++)
            arr[i] = temp[i-(arr.length-k)];
    }

    static void main() {
        int [] myArr = {1,2,3,4,5,6,7,8};
        rotateArrayByKPlacesBrute(myArr,3);
        for(int i : myArr)
            System.out.print(i+" ");
    }
}
