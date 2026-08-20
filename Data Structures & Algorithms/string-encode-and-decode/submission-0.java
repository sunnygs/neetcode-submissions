class Solution {
    public String encode(List<String> strs) {
        List<Integer> sizes = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            int size = s.length();
            sb.append(size).append(",");
        }
        sb.append("#");
        for (String s : strs) sb.append(s);

        return sb.toString();
    }

    public List<String> decode(String str) {
        int i = 0;
        List<Integer> sizes = new ArrayList<>();
        while (str.charAt(i) != '#') {
            StringBuilder curr = new StringBuilder();
            while (str.charAt(i) != ',') {
                curr.append(str.charAt(i));
                i++;
            }
            sizes.add(Integer.parseInt(curr.toString()));
            i++;
        }i++;

        List<String> res = new ArrayList<>();
           for(int sz : sizes){
            res.add(str.substring(i,i+sz));
            i = i+sz;
           }

             return res;  
           }
    }
