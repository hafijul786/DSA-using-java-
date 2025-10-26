
import java.util.Scanner;


// import java.util.Scanner;

// public class example {
//     public static void DecreasingOrder(int n) {
//         if (n == 1) { // base case
//             System.out.print(n);
//             return;
//         }
//         System.out.print(n + " ");
//         DecreasingOrder(n - 1); // recursive call
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter n: ");
//         int n = sc.nextInt();

//         System.out.print("The decreasing order is: ");
//         DecreasingOrder(n);
//     }
// }


//*********** First N natural Number*********//

public class example{
    public static int FirstNatural(int n){
        if(n==1){
            return 1;
        }
        return n+FirstNatural(n-1);

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your number:");
        int n=sc.nextInt();

        System.out.println("the first n natural number is:"+FirstNatural(n));
        
    }
}