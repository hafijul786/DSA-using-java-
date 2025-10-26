
import java.util.Scanner;

public class exampl{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number between 1 and 5 ==");
        int number=sc.nextInt();
        switch(number){
            case 1: 
            System.out.println("Smamosa available hai");
            break;
            case 2:
            System.out.println("Burger is available");
            break;
            case 3:
            System.out.println("Momos are Available");
            break;
            case 4:
            System.out.println("Tiki are available");
            break;
            default:
            System.out.println("bhai sahab sab kuchh khatam hai");

        }
    }

}