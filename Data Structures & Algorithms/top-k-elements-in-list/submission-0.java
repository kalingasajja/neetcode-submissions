class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer,Integer> map = new HashMap<>();

        for(int num : nums){
            map.put(num, map.getOrDefault(num,0)+1);

        }

        List<Integer> sorted = map.entrySet().stream()
        .sorted(Map.Entry.<Integer,Integer>comparingByValue().reversed())
        .map(Map.Entry::getKey)
        .toList();
        
        int ans[] = new int[k];
        int i=0;
        for(Integer key : sorted){
            ans[i]= key;
            i++;
            if(i==k) break;
        }

        return ans;
        
    }
}
