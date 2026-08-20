class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> group = new HashMap<>();

        for(String s: strs){

            char[] temp = s.toCharArray();
            Arrays.sort(temp);
            String sorteds = new String(temp);

            group.computeIfAbsent(sorteds, key -> new ArrayList<>()).add(s);
            
        }

        List<List<String>> res = new ArrayList<>();

        for(List<String> lists : group.values())
        res.add(lists);

        return res;
    }
}
