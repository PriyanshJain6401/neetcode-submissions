// class Solution {
//     public int maxProfit(int[] prices) {
//         int n=prices.length;
//         int l=0;
//         int r=1;
//         int res=0;
//         while(r<n){
//          if(prices[r]>=prices[l]){
//             res=Math.max(res,prices[r]-prices[l]);
//          }else{
//             l=r;
//          }
//          r++;
//         }
//         return res;
//     }
// }


class Solution {
    public int maxProfit(int[] prices) {
        int n= prices.length;
        int[]dp= new int[n];
        dp[0]=0;
        int minBuy=prices[0];
        for(int i=1;i<n;i++){
            dp[i]=Math.max(dp[i-1],prices[i]-minBuy);
            minBuy=Math.min(prices[i],minBuy);
        }
        return dp[n-1];
    }
}
