class Solution {
    public int characterReplacement(String s, int k) {
        int len= s.length();
        int maxfreq =0,res =0,l=0;
        Map<Character,Integer> freq = new HashMap<>();
        for(int r=0;r<len;r++){
            int temp = freq.getOrDefault(s.charAt(r),0);
            freq.put(s.charAt(r),temp+1);
            maxfreq = Math.max(maxfreq,freq.get(s.charAt(r)));
            while(r-l+1 - maxfreq > k){
                freq.put(s.charAt(l), freq.get(s.charAt(l))-1);
                l++;
            }
            res = Math.max(r-l+1,res);
        }
        return res;
    }
}
