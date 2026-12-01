class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        return Math.max(houserob(nums,0,n-2),houserob(nums,1,n-1));
    }
    public int houserob(int[] nums,int a,int b){
        int[] dp=new int[nums.length];
        if(a==b){
            return nums[a];
        }
        dp[a]=nums[a];
        dp[a+1]=Math.max(nums[a],nums[a+1]);
        for(int i=a+2;i<=b;i++){
            dp[i]=Math.max(nums[i]+dp[i-2],dp[i-1]);
        }
        return dp[b];
    }
}