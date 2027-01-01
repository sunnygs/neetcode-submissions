class Solution {
    public String minWindow(String s, String t) {
        
        Map<Character,Integer> tcount = new HashMap<>();
        for(char c : t.toCharArray()){
            tcount.put(c,tcount.getOrDefault(c,0)+1);
        }
        int need = tcount.size();
        int anslen = Integer.MAX_VALUE;
        int[] ans = {-1,-1};

        int l =0, have=0;
        Map<Character,Integer> window = new HashMap<>();
        for(int r=0;r<s.length();r++){
            char c = s.charAt(r);
            window.put(c, window.getOrDefault(c,0)+1);

            if(tcount.containsKey(c) && tcount.get(c).equals(window.get(c)))
             have++;

             while(have == need){
                if(r-l+1 < anslen){
                    anslen = r-l+1;
                    ans[0] = l;
                    ans[1] =r;
                }
                char left = s.charAt(l);
                window.put(left,window.get(left)-1);
                if(tcount.containsKey(left) && tcount.get(left)> window.get(left))have--;
                l++;
             }
        }
        return anslen == Integer.MAX_VALUE ? "" : s.substring(ans[0],
        ans[1]+1);
    }
}
/*
t : shopping list
s : strechable bag
s = "OUZODYXAZV", t = "XYZ"

*/