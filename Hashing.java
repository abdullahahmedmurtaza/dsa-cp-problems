import java.util.*;
class Hashing{
    
    int[] testArr = new int[Integer.MAX_VALUE-1];
    
    public static void main(String[] args){
        int[] arr = new int[5];
        int[] frequencyArray = new int [13];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i <= arr.length-1; i++){
            arr[i] = sc.nextInt();
        }
        
        //Printing the array
        for(int i : arr){
            System.out.println(i + " ");
        }
        
        int count = 0;
        int requiredNum = 3;
        for(int i = 0; i<= arr.length-1; i++){
            if(requiredNum == arr[i]) frequencyArray[requiredNum] = ++count;
        }
        System.out.println("The frequency of the required num is : "+frequencyArray[requiredNum]);
        
        // int[] testArr2 = new int [100000000+1]; // Out of Memory
        
        Hashing hash_obj = new Hashing();//object tries to create the huge array above.
        
    }
}