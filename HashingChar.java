import java.util.*;
class HashingChar{
    
    public static void main(String[] args){
        String str = "abdullah";
        int [] frequencyArray = new int[256];
        char[] arr = new char[str.length()];
        
        for(int i = 0; i<=arr.length-1; i++){
            arr[i] = str.charAt(i);
        }
        
        int count = 0;
        char requiredChar = 'a';
        for(int i = 0; i <= arr.length-1; i++){
            if(requiredChar == arr[i]){
                count++;
                frequencyArray[arr[i]-'a'] = count;
            }
        }
        
        System.out.println("The required char appears "+frequencyArray[requiredChar]+" times.");
        
    }
}