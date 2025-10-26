

//     public static void maxSubArraySum(int number[]) {
//         int currSum=0;
//         int maxSum=Integer.MIN_VALUE;
        

//         for(int i=0; i<number.length; i++){
//             int start=i;
//             for(int j=i; j<number.length; j++){
//                 int end=j;
//                 currSum=0;

//                 for(int k=i; k<=j; k++){

//                     currSum=currSum+number[k];
  
//                 }
//                 System.out.println(currSum);
//                 if(currSum>maxSum){
//                     maxSum=currSum;
//                 }
// //             }
// //         }
// //         System.out.println("the Max Sum is="+maxSum);
// //     }
// //     public static void main(String args[]){
// //         int number[]={1,-2,6,-1,3};
// //         maxSubArraySum(number);

// //     }
// // }  





// //2ND METHOD PREFIX METHOD;
// public class example{
//     public static void maxSubarraySum(int number[]){
//         int n=number.length;
//         int prefix[]=new int[n];

//         prefix[0]=number[0];
//         for(int i=1; i<n; i++){
//             prefix[i]=prefix[i-1]+number[i];
//         }

//         int maxSum=Integer.MIN_VALUE;
//         for(int i=0; i<n; i++){
//             for(int j=i; j<n; j++){
//                 int currSum=(i==0)?prefix[j]:prefix[j]-prefix[i-1];

//                 if(currSum>maxSum){
//                     maxSum=currSum;
//                 }
//             }

//         }
//         System.out.println("the max sum is="+maxSum);

//     }
//     public static void main(String[] args) {
//         int number[]={4,2,3,8,6,4,5};
//         maxSubarraySum(number);
//     }
// }

///NOE TIME COMPLEXITY REDUCED AND TC OF THIS CODE IS--
//O(N^2)

//KADANS ALGO;

public class example{

    public static void kadansAlgo(int numbers[]){
        int currSum=0;
        int maxSum=Integer.MIN_VALUE;
        int n=numbers.length;

        for(int i=0; i<n; i++){
            currSum+=numbers[i];
            if(currSum>maxSum){
                maxSum=currSum;
            }
            if(currSum<0){
                currSum=0;
            }
        }
        System.out.println("the max sum is="+maxSum);
    }
    public static void main(String[] args) {
        int numbers[]={2,5,6,3,5,-5,-5,8,7};
        kadansAlgo(numbers);
    }
}