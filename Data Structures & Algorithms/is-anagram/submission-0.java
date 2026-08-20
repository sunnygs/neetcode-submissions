class Solution {
    public boolean isAnagram(String s, String t) {
        // s= abc , t = bca
        int[] sarr = new int[26];
        int[] tarr= new int[26];
        for(char ch : s.toCharArray()){
            sarr[ch -'a']++;
        }
        for(char ch : t.toCharArray()){
            tarr[ch -'a']++;
        }

        for(int i=0;i<26;i++)
          if(sarr[i] != tarr[i]) return false;

          return true;
    }
}
