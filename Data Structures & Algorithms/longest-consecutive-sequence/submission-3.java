class Solution {
    public int longestConsecutive(int[] nums) {
      if(nums.length == 0) return 0;
        Set<Integer> set = new HashSet<>();
        for(int n : nums)set.add(n);
         int  longest =1;
        for(int n : nums){
            if(!set.contains(n-1)){
              int length =1;
               while(set.contains(n+length)){
                  length++;
                  longest = Math.max(longest,length);
               }
            }
        }
        return longest;
    }
}


