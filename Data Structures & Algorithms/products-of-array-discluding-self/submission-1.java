class Solution {
   /*
   The product of all numbers except the one at index i is equal to the product of all numbers to its left multiplied by the product of all numbers to its right. This solution precalculates those left products (prefixes) and right products (suffixes) using two independent passes through the array.
   */
    public int[] productExceptSelf(int[] nums) {
         int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];

        int prod =1;
                                 // 1 2 4 6
        for(int i=0;i<n;i++){
          prefix[i] = prod;         
          prod = prod * nums[i];
        }                       // 1 1 2 8
         prod =1;
        for(int j = n-1;j>=0;j--){
         suffix[j] = prod;
         prod = prod * nums[j];
        }                    //    48 24 6 1

        int[] res = new int[n];
        for(int i=0;i<n;i++)
        res[i] = prefix[i]*suffix[i];

        return res;
    }
}  



