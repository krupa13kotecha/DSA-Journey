//increasing order (1 to n)
import java.util.*;
class Recursion_2 {
    public static void printIncreasing(int n){
        if(n==1){
            System.out.println(1);
            return;
        }
        printIncreasing(n-1);
        System.out.println(n);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        printIncreasing(n);
        sc.close();
    }
}


