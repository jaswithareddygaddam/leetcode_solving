class Solution {
    public int[] shuffle(int[] nums, int n) {
        int m=nums.length;
        int[] res=new int[m];
        int i=0;
       while(i<n){
        res[i*2]=nums[i];
        res[i*2+1]=nums[n+i];
        i++;
       }
       return res;
    }
}