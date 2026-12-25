class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0,right=0;
        int n = s.length();
        int max = 0;
        Set<Character> set = new HashSet<>();
        while (right < n){
            if(!set.contains(s.charAt(right))){
                set.add(s.charAt(right));
                max = Math.max(max,right - left +1);
                right++;
                
            }else{
               
                while(set.contains(s.charAt(right)) && left < right){
                    set.remove(s.charAt(left));
                    left++;
                }
                set.add(s.charAt(right));
                right++;
            }
        }

        return max;
    }
}
