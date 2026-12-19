class Solution {
    public long minCost(long nums[],long cost[],int k,long dp[],int i){
        int n=nums.length;
        if(i==n){
            return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        long ans=Long.MAX_VALUE;
        for(int j=i;j<n;j++){
            long sumNums=nums[j];
            long sumCost=cost[j]-(i>0 ? cost[i-1]:0);
            long segmentCost=sumNums*sumCost;
            long current=segmentCost+(long)k*(cost[n-1]-(i>0 ? cost[i-1]:0))+minCost(nums,cost,k,dp,j+1);
            ans=Math.min(current,ans);
        }
        return dp[i]=ans;
 
    }
    public long minimumCost(int[] nums, int[] cost, int k) {
        long prefixNums[]=new long[nums.length];
        long prefixCost[]=new long[cost.length];
        prefixNums[0]=nums[0];
        prefixCost[0]=cost[0];
        for(int i=1;i<nums.length;i++){
            prefixNums[i]=prefixNums[i-1]+nums[i];
            prefixCost[i]=prefixCost[i-1]+cost[i];
        }
        long dp[]=new long[cost.length];
        Arrays.fill(dp,-1L);
        return minCost(prefixNums,prefixCost,k,dp,0);
    }
}