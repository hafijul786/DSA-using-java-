
import java.util.Scanner;

public class example{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int num=sc.nextInt();
        int i=1;
        while(i<=10){
            System.out.println("the number is="+i*num);
            i++;

        }
        System.out.println("this the table of your given number");
    }
}