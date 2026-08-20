class Solution {
    public int maxArea(int[] h) {
        int n = h.length;
        int left =0;
        int right = n-1;
         int maxarea = 0;

         while(left < right){
            int curr = (right - left) * Math.min(h[left],h[right]);
            maxarea = Math.max(curr,maxarea);
            if(h[left]<= h[right]) left++;
            else right--;
         }
         return maxarea;
    }
}
