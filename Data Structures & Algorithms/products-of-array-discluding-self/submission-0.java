class Solution {
    public int[] productExceptSelf(int[] nums) {
         int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];

        int prod =1;

        for(int i=0;i<n;i++){
          prefix[i] = prod;
          prod = prod * nums[i];
        }
         prod =1;
        for(int j = n-1;j>=0;j--){
         suffix[j] = prod;
         prod = prod * nums[j];
        }

        int[] res = new int[n];
        for(int i=0;i<n;i++)
        res[i] = prefix[i]*suffix[i];

        return res;
    }
}  



