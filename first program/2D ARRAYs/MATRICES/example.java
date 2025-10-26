
import java.util.Scanner;

public class example{
    public static void main(String args[]){
        int matrix[][]=new int[3][3];
        int n=matrix.length; 
        int m=matrix[0].length;

        Scanner sc=new Scanner(System.in);
        System.out.println("enter the element of matrix=");
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                matrix[i][j]=sc.nextInt();
            }
        }
 
          for(int i=0; i<n; i++){
            for(int j=0; i<m; j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }

    }
}

// import java.util.Scanner;

// public class example {
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter number of rows: ");
//         int n = sc.nextInt();
//         System.out.print("Enter number of columns: ");
//         int m = sc.nextInt();

//         int matrix[][] = new int[n][m];

//         System.out.println("Enter the elements of matrix:");
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < m; j++) {
//                 matrix[i][j] = sc.nextInt();
//             }
//         }

//         System.out.println("Matrix is:");
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < m; j++) {
//                 System.out.print(matrix[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }
// }
