
import java.util.Scanner;

public class example{
    public static void main (String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Ebnter the first number");
        int a=sc.nextInt();
        System.out.println("Enter your second  umber");
        int b=sc.nextInt();
        System.out.println("Enter your third  umber");
        int c=sc.nextInt();
        System.out.println((a>b)&&(a>c));
        System.out.println((a==b)&&(a!=c));

    }
}