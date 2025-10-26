
import java.util.Scanner;

public class input_output{
    public static void main(String[] args) {
        int marks[]=new int[100];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your physics marks=");
        marks[0]=sc.nextInt();
        System.out.println("Enter your chemistery marks=");
        marks[1]=sc.nextInt();
        System.out.println("Enter your Urdu marks=");
        marks[2]=sc.nextInt();
        System.out.println("Enter your math marks=");
        marks[3]=sc.nextInt();
        System.out.println("the pysics marks is="+marks[0]);
        System.out.println("the chemistry marks is="+marks[1]);
        System.out.println("the Urdu  marks  is="+marks[2]);
        System.out.println("the math marks is="+marks[3]);
        marks[3]=100;
        System.out.println("the math marks is="+marks[3]);
        float prcent=(marks[0]+marks[1]+marks[2]+marks[3])/4;
         System.out.println("the total pecentage is="+prcent + "%");
    }
}