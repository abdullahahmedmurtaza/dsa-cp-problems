package RotateArrayByOnePlace;

class RotateArrayByOnePlace {
//    Optimal solution --> Time complexity O(n), Space Complexity O(1);
    static void rotateArrayByOnePlace(int[] arr){
        int temp = arr[0];
        for(int i = 1; i < arr.length; i++){
            arr[i-1] = arr[i];
        }
        arr[arr.length-1] = temp;
    }

    public static void main(String[] args) {
        int[] myArr = {1,2,3,4,5,6};
        rotateArrayByOnePlace(myArr);
        for (int i : myArr)
            System.out.print(i + " ");
    }
}
