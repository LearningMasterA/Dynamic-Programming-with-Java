public class MinCostClimbingStairs {
//    public int minCostClimbingStairs(int[] cost) {

// Top - Down Approach
        //     int n=cost.length;
        //     int[] dp=new int[n+1];
        //     for(int i=0;i<=n;i++){
        //         dp[i]=-1;
        //     }
        //     return Math.min(minCost(cost,dp,n-1),minCost(cost,dp,n-2));
        // }
        // public int minCost(int[] cost,int[] dp,int n){
        //     if(n<0) return 0;
        //     if(n<=1) return cost[n];
        //     if(dp[n]!=-1) return dp[n];
        //     dp[n]=cost[n]+Math.min(minCost(cost,dp,n-1),minCost(cost,dp,n-2));
        //     return dp[n];
        // }



// Bottom Up approach
        // public int minCostClimbingStairs(int[] cost) {
        //     int n=cost.length;
        //     int[] dp=new int[n];
        //     dp[0]=cost[0];
        //     dp[1]=cost[1];
        //     for(int i=2;i<n;i++){
        //         dp[i]=cost[i]+Math.min(dp[i-1],dp[i-2]);
        //     }
        //     return Math.min(dp[n-1],dp[n-2]);
        // }



    
        // Space Optimization
        public int minCostClimbingStairs(int[] cost) {
            int n=cost.length;
            int prev1=cost[1];
            int prev2=cost[0];
            for(int i=2;i<n;i++){
                int curr=cost[i]+Math.min(prev1,prev2);
                prev2=prev1;
                prev1=curr;
            }
            return Math.min(prev1,prev2);

        }
}
