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

    static void reverseRange(int[] arr, int left, int right){
        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left ++;
            right --;
        }
    }
    static void rotateArrayByKPlacesOptimal(int[] arr, int k){
        k %= arr.length;
        if(k==0)
            return;
        reverseRange(arr,0,k-1);
        reverseRange(arr,k+1,arr.length-1);
        reverseRange(arr,0,arr.length-1);
    }

    static void main() {
        int [] myArr = {1,2,3,4,5,6,7,8};
        int [] myArr2 = {1,2,3,4,5,6,7,8};
        rotateArrayByKPlacesBrute(myArr,3);
        for(int i : myArr)
            System.out.print(i+" ");
        rotateArrayByKPlacesBrute(myArr2,3);
        System.out.println();
        for(int i : myArr2)
            System.out.print(i+" ");
    }
}
