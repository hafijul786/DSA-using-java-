
import java.util.Scanner;

public class example{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of rows=");
        int rows=sc.nextInt();
        System.out.println("Enter number of coloumn=");
        int column=sc.nextInt();

        if(rows<=0||column<=0){
            System.out.println("rows and coloumn must be positive number:");
            return;
        }
        for(int r=1; r<=rows; r++){
            for(int c=1; c<=column; c++){
                if(r==1||r==rows||c==1||c==column){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }

            }
            System.out.println();
        }

    }
}