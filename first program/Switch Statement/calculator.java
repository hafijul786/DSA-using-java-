
import java.util.Scanner;

public class calculator{
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number=");
        int a=sc.nextInt();
        System.out.println("enter secon number=");

        int b=sc.nextInt();
        System.out.println("Enter any operation that you performs=");
        char operation=sc.next().charAt(0);
        
        switch(operation){
            case '+':
            System.out.println("the sum of two number is="+(a+b));
            break;
            case '-':
            System.out.println("the substraction of two number is="+(a-b));
            break;
            case '*':
            System.out.println("the multplication of two number is=="+(a*b));
            break;
            case '/':
            System.out.println("the division of two number is ="+(a/b));
            break;
            case '%':
            System.out.println("the modulus of two number is="+(a%b));
            break;
            default:
            System.out.println("no operation perfoms on the number");
        }
    }

}