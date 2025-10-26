public class example{

    public static boolean staircaseSearch(int matrix[][],int key){
        int rows=0;
        int n=matrix.length;
         int col=matrix[0].length-1;

        while(rows<n && col>=0){
            if(matrix[rows][col]==key){
                System.out.println("found key at ("+rows+ ","+col+")");
                return true;
            }

            else if (key<matrix[rows][col]){
                col--;
            }
            else{
                rows++;
            } 
        }
        System.out.println("key not found:");
        return false;

    }
    public static void main(String[] args) {
        int matrix[][]={{10,20,30,40},
                        {15,25,35,45},
                        {27,29,37,48},
                        {32,33,39,50}};
                        int key=33;
       staircaseSearch(matrix, key);

    }
}