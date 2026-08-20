class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int num : nums){
          int temp =  map.getOrDefault(num,0);
         System.out.println(num +" ,"+ temp);
           map.put(num,temp+1);
           if(map.get(num) >1) return true;
        }
        return false;
    }
}