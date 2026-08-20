class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        Map<Integer,Integer> counts = new HashMap<>();
        int[] res = new int[k];

        for(int n : nums){
           int val = counts.getOrDefault(n,0);
           counts.put(n,val+1);
        }

        PriorityQueue<Map.Entry<Integer,Integer>> pq = new PriorityQueue<Map.Entry<Integer,Integer>>((a,b) -> b.getValue() - a.getValue());

        pq.addAll(counts.entrySet());

        for(int i=0;i<k;i++){
           res[i] = pq.poll().getKey();
        }

       return res;
    }
}
