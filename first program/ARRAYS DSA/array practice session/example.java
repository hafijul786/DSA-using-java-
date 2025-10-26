
import java.util.Scanner;

public class example{
    public static void ReverseArray(int arr[]){
        int first=0;
        int n=arr.length;
        int last=n-1;

        while(first<last){
            int temp =arr[first];
            arr[first]=arr[last];
            arr[last]=temp;
            first++;
            last--;
            
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter size of an array:");
        int n=sc.nextInt();

        int arr[]=new int[n];
        System.out.print("enter"+n+"element=");
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }

        ReverseArray(arr);
        System.out.print("the reverse array is=");

        for(int i=0; i<arr.length; i++){
            System.out.print(+arr[i]+" "); 

        }

    }
}
