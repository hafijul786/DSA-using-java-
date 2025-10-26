import java.util.Scanner;
public class example {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter your first number=");
        int num1 = sc.nextInt();

        System.out.println("enter your second number=");
        int num2 = sc.nextInt();

        int sum = num1 + num2;
        System.out.println("the sum of two number==" + sum);

        int modul = num1 % num2;
        System.out.println("the modulus of two number is==" + modul);

        float div = (float) num1 / num2; // ensures decimal division
        System.out.println("the div of two number is==" + div);

        int increa=++num1;
        System.out.println(increa);

         int incre=num1++;
        System.out.println(incre);

      
    }
}
 