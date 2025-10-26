import java.util.Scanner;

public class example{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter value of A=");
        int a=sc.nextInt();
        System.out.println("Enter value of B=");
        int b=sc.nextInt();
        System.out.println("Enter value of C=");
        int c=sc.nextInt();
        if(a>b && a>c){
            System.out.println("the a is greater number="+a);
        }
        else if(b>a && b>c){
            System.out.println("the b is greater="+b);
        }
        else{
            System.out.println("the c is greater="+c);
        }

    }
}