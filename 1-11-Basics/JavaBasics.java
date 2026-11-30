/*public class JavaBsics {
    public static void main(String[] args) {
        byte b = 8;
        System.out.println( b); 
        char c = 'A';
        System.out.println( c);
        boolean bool = true;
        System.out.println( bool);
        float f = 3.14f;
        System.out.println( f);
        int i = 100;
        System.out.println( i);
        long l = 100000L;
        System.out.println( l);
        short s = 10;
        System.out.println( s);
    }
}*/

/*import java.util.*;

public class JavaBsics {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        
        int sum = a + b + c;
        int avg = sum / 3;
        System.out.println("Average of three numbers is: " + avg);
        sc.close();
    }
}*/

// IF ELSE CONDITIONAL STATEMENT
//import java.util.*;
// public class JavaBsics{
//     int a = 10;
//     int b = 20;
//     if (a>b){
//         System.out.println("a is greater than b");
//     } else {
//         System.out.println("b is greater than a");
//     }

// }

//PRINT ODD OR EVEN
// import java.util.*;
// public class JavaBsics{
//     int a = 20;
//     if (a%2==0){
//         System.out.println("a is even");
//     } else {
//         System.out.println("a is odd");
//     }
// }


//INCOME TAX CALCULATOR
// import java.util.*;
// public class JavaBsics{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter your income: ");
//         double income = sc.nextDouble();
//         double tax = 0;
//         if (income <= 250000){
//             tax = 0;
//         } else if (income <= 500000){
//             tax = (income - 250000) * 0.05;
//         } else if (income <= 1000000){
//             tax = (income - 500000) * 0.2 + 12500;
//         } else {
//             tax = (income - 1000000) * 0.3 + 112500;
//         }
//         System.out.println("Your income tax is: " + tax);
//         sc.close();
//     }
// }


//SWITCH CASE STATEMENT
import java.util.*;
public class JavaBsics{
    public static void main(String args[]{
        int num=2;
        switch(num){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day");
        }
    })
}
