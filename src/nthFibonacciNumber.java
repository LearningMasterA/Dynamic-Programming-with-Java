public class nthFibonacciNumber {
    public int fib(int n) {
        if(n==0 || n==1){
            return n;
        }
        int[] dp=new int[n+1];
        for(int i=0;i<=n;i++){
            dp[i]=-1;
        }
        return isP(dp,n);
    }
    public int isP(int[] dp,int n){
        if(n==0 || n==1){
            return n;
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        dp[n]= isP(dp,n-1)+isP(dp,n-2);
        return dp[n];
    }

}
