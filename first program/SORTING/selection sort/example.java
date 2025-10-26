public class example{
    public static void SelectonSort(int arr[]){
        int n=arr.length;
        for(int i=0; i<n-1; i++){
            int minPos=i;
            for(int j=i+1; j<n; j++){
                if(arr[minPos]>arr[j]){
                    minPos=j;
                }
            }
            //swap

            int temp=arr[minPos];
            arr[minPos]=arr[i];
            arr[i]=temp;

        }
    }
       public static void ReturArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");

        } 
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[]={ 10,52,0,15,32,89,35,16,12,14};
        SelectonSort(arr);
        
        ReturArr(arr);

    }
}