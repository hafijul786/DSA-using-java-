
// import java.util.Scanner;


// import java.util.Scanner;

// public class  example{

//     public static int ReveseNumber(int num){
//             int ReverseNumber=0;
//                while (num>0) { 
//                 int lastDigit=num%10;
//                 num=num/10;
//                 ReverseNumber=ReverseNumber*10+lastDigit;

            
//         }
//         return ReverseNumber;

//     }
//     public static void main(String[] args) {
//          Scanner sc=new Scanner(System.in);
//             System.out.println("Enter any Number Fe reverse=");
//              int num=sc.nextInt();

//        int ans=ReveseNumber(num);
//        System.out.println("the reverse number is="+ans);

//        if(ans==num){
//         System.out.println("PAlindrome number");
//        }
//         else{
//             System.out.println("not palindrom number");
//         }
//     }
// }



// public class example{

//     public static int sumOfdigi(int num){
//         int sum=0;
//         while (num>0) { 

//             int lastDigit=num%10;

//             sum=sum+lastDigit;
//             num=num/10;

            
//         }
//         return sum;

//     }
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter any number=");
//         int num=sc.nextInt();

//         int ans=sumOfdigi(num);
//         System.out.println("the sum of digit is="+ans);
//     }
// }


public class example{
    public static void main(String[] args) {
        int a=5;
        int b=10;

        swap(a,b);
        
        System.out.println(a);
        System.out.println(b);
    }

    public static void swap(int a,int b){
        int temp=a;
        a=b;
        b=temp;
    }
}