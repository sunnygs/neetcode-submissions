class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int[] leftmax = new int[n];
        int[] rightmax = new int[n];
         int lmax =0,rmax =0;
        for(int i=0;i<n;i++){
            lmax = Math.max(lmax,height[i]);
            leftmax[i]=lmax;
        }
        for(int i=n-1;i>=0;i--){
         rmax = Math.max(rmax,height[i]);
         rightmax[i]=rmax;
        }
        int ans=0;

        for(int j=0;j<n;j++){
         ans += Math.min(leftmax[j],rightmax[j]) - height[j];
        }
        return ans;
    }
}
/*
0 2 0 3 1 0 1 3 2 1
0 2 2 3 3 3 3 3 3 3
3 3 3 3 3 3 3 3 2 1

0 2 2 3 3 3 3 3 2 1
0 2 0 3 1 0 1 3 2 1
0 0 2 0 2 3 2 0 0 0 */