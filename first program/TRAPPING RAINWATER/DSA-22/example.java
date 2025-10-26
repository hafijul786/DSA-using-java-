// public class example{

//     public static int TrappedRainWater(int hight[]){
//         int n=hight.length;

//         //Calculate leftmax bundary array//

//         int leftmax[]=new int[n];

//         leftmax[0]=hight[0];
//         for(int i=1; i<n; i++){
//             leftmax[i]=Math.max(hight[i],leftmax[i-1]);
//         }
//         //RightMax boundary array//

//         int RightMax[]=new int[n];
//         RightMax[n-1]=hight[n-1];
//         for(int i=n-2; i>=0; i--){
//             RightMax[i]=Math.max(hight[i],RightMax[i+1]);
//         }

//         int TrappedRainWater=0;
//         for(int i=0; i<n; i++){
//             int Waterlevel=Math.min(leftmax[i],RightMax[i]);

//             TrappedRainWater+=Waterlevel-hight[i];
//         }
//         return TrappedRainWater;

//     }
//     public static void main(String[] args) {
//         int hight[]={4,2,0,6,3,2,5};
//        int ans= TrappedRainWater(hight);
//        System.out.println(ans);
        
//     }
// }



//PRACTICE//

public class example{

    public static int TrappedRainWater(int height[]){
        int n=height.length;
        int leftmax[]=new int[n];
        leftmax[0]=height[0];
        for(int i=1; i<n; i++){
            leftmax[i]=Math.max(height[i],leftmax[i-1]);
        }

        int RightMax[]=new int[n];
        RightMax[n-1]=height[n-1];
        for(int i=n-2; i>=0; i--){
            RightMax[i]=Math.max(height[i],RightMax[i+1]);
        }

        int TrappedRainWater=0;
        for(int i=0; i<n; i++){
            int Waterlevel=Math.min(leftmax[i],RightMax[i]);
            TrappedRainWater+=Waterlevel-height[i];
        }
        return TrappedRainWater;

    }
    public static void main(String[] args) {
        int height[]={4,2,0,6,3,2,5};

        int ans=TrappedRainWater(height);

        System.out.println(ans);
    }
}