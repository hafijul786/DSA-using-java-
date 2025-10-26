
import java.util.Scanner;

public class example{
    public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
//         System.out.println("enter your number=");
//         int num=sc.nextInt();
//         String type=((num%2)==0)? "Even":"Odd";
//         System.out.println("the your number is=="+type);
Scanner sc=new Scanner(System.in);
System.out.println("Enter your marks==");
int marks=sc.nextInt();
String Result=marks>=33? "pass": "fail";
System.out.println(Result);
    }
}