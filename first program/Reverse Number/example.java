
import java.util.Scanner;

public class example{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter any number that want to reverse=");
        int num=sc.nextInt();
        int lastDigit;
        int rev=0;
        int original=num;

        while(num!=0){
            lastDigit=num%10;
            rev=rev*10+lastDigit;
            num=num/10;
        }
         System.out.println("the original number is="+original);
        System.out.println("the reverse number is="+rev);
    }
}