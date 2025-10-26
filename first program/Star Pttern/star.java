
// import java.util.Scanner;

// public class star{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter any number");
//         int num=sc.nextInt();
//         for(int i=1; i<=num; i++){
//             for(int j=1; j<=i; j++){
//                 System.out.print("*");

//             }
//             System.out.println("");
            
//         }
//     }
// }




// import java.util.Scanner;

// public class star{
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter any number");
//         int num=sc.nextInt();
//         for(int i=num; i>=1; i--){
//             for(int j=1; j<=i; j++){
//                 System.out.print("*");
//             } 
//             System.out.println("");
//         }
//     }
// }



import java.util.Scanner;

public class star{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any number");
        int num=sc.nextInt();
        for(int i=num; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print(j);
            }
            System.out.println("");
        }
    }
}

