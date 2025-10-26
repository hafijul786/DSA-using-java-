
import java.util.Scanner;
public class example{
    public static int LinearSearch(int numbers[],int key) {
        for(int i=0; i<numbers.length; i++){
            if(numbers[i]==key){
                return i;
            }
        }
        return -1;
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Size of array=");
        int n=sc.nextInt();
        int numbers[]=new int[100];

        System.out.println("Enter the "+ n +" elements=");
        for(int i=0; i<n; i++){
            numbers[i]=sc.nextInt();
        }
        System.out.println("enter element to search=");
        int key=sc.nextInt();

        int index=LinearSearch(numbers, key);
        if(index==-1){
            System.out.println("the Element is not Found");

        }
        else{
            System.out.println("the Element found at index:"+index);
        }
    }
}