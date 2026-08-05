import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        while(true){
            System.out.print(n+" ");
            if (n==1) break;
            if(n%2 == 0) {
                n /= 2;
            }
            else if(n%2 == 1) n = n*3+1;
        }
        System.out.println();
    }
}