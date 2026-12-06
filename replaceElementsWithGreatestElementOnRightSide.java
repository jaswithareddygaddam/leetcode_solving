class Solution {
    public int[] replaceElements(int[] arr) {
        int n=arr.length;
        int[] res=new int[n];
        for(int i=0;i<n;i++){
            int max=0;
            for(int j=i+1;j<n;j++){
                 max=Math.max(arr[j],max); 
            }
            if(i==n-1){
                max=-1;
            }
            res[i]=max;
        }
        return res;
    }
}