class CountDigits {
    
    //Brute Force Solution.
    
    static int countDigitsBrute(int n){
        int count = 0;
        while(n>0){
            n/=10;
            count++;
        }
        return count;
    }
    
    // Optimal Solution.
    
    static int countDigitsOptimal(int n){
        return (int) (Math.log10(n) + 1);
    }
    
    public static void main(String[] args) {
        System.out.println(countDigitsBrute(400));
        System.out.println(countDigitsOptimal(38989));
    }
}