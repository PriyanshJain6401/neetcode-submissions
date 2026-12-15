// class Solution {
//     public int trap(int[] height) {
//         int[]leftMax= new int[height.length];
//         int[]rightMax= new int[height.length];
//         leftMax[0]=height[0];
//         for(int i=1;i<height.length;i++){
//            leftMax[i]=Math.max(leftMax[i-1],height[i]);
//         }
//         rightMax[height.length-1]=height[height.length-1];
//         for(int i=height.length-2;i>=0;i--){
//             rightMax[i]=Math.max(rightMax[i+1],height[i]);
//         }
//         int trap=0;
//         for(int i=0;i<height.length;i++){
//             trap+=Math.min(rightMax[i],leftMax[i])-height[i];
//         }
//         return trap;
//     }
// }

// This was wrong because what if two bars are so high that the area between them istelf is maximum but the area trapped before and after this big bars is not counted here.
// class Solution {
//     public int trap(int[] height) {
//         int n=height.length;
//         int l=0;
//         int r=n-1;
//         int area=0;
//         int x=0;
//         int y=0;
//         while(l<r){
//             int cal= (r-l)*Math.min(height[l],height[r]);
//             if(area<cal){
//                 area=cal;
//                 x=l;
//                 y=r;
//             }
//             if(height[l]<height[r]){
//                 l++;
//             }else{
//                 r--;
//             }
//         }
//         for(int i=x;i<=y;i++){
            
//         }
//     }
// }



class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int l=0;
        int r=n-1;
        int leftMax=height[0];
        int rightMax= height[n-1];
        int trap=0;
        while(l<r){
            if(height[l]<height[r]){
                l++;
                leftMax=Math.max(height[l],leftMax);
                trap+=leftMax - height[l];
            }else{
                r--;
                rightMax=Math.max(height[r],rightMax);
               trap+=rightMax - height[r];
            }
        }
        return trap;
    }
}
