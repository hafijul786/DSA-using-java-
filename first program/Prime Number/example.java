
import java.util.Scanner;

public class example{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Any Number=");
        int num=sc.nextInt();

        if(num==2){
            System.out.println("num is the prime:");
        }
        else{
            boolean isPrime=true;
            for(int i=2; i<num-1; i++){
                if(num%2==0){
                    isPrime=false;
                }
            }
            System.out.println("your enter number is="+num);
            if(isPrime==true){
                System.out.println("the number is prime");
            }
            else{
                System.out.println("the number is not prime");
            }
        }
    }
}