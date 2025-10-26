// public class example{

//     public static int buyAndSellStocks(int prices[]){
//         int buyPrice=Integer.MAX_VALUE;
//         int maxProfit=0;


//         for(int i=0; i<prices.length; i++){
//             if(buyPrice<prices[i]){
//                 int profit=prices[i]-buyPrice;

//                 maxProfit=Math.max(maxProfit,profit);
//             }
//             else{
//                 buyPrice=prices[i];
//             }

//         }
//         return maxProfit;

//     }
//     public static void main(String[] args) {
//         int price[]={7,1,5,3,6,4 };
//         int ans=buyAndSellStocks(price);
//         System.out.println(ans);
//     }
// }

//PRACTICE

public class example{

    public static int BuyAndSell(int prices[]){
        int maxProfit=0;
        int buyPrice=Integer.MAX_VALUE;

        int n=prices.length;
        for(int i=0; i<n; i++){
            if(buyPrice<prices[i]){
                int profit=prices[i]-buyPrice;
                maxProfit=Math.max(maxProfit,profit);
            }
            else{
                buyPrice=prices[i];
            }
        }
         return maxProfit;
    }
    public static void main(String[] args) {
        int prices[]={7,1,5,3,6,4};
        int ans=BuyAndSell(prices);
        System.out.println(ans);
    }
}