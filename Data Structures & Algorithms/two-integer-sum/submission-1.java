class Solution {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer,Integer> map = new HashMap<>();
        int n = nums.length;

        map.put(nums[0],0);
        for(int i=1;i<n;i++){
            int complement = target-nums[i];

            if(map.containsKey(complement)) {
                
                return new int[]{map.get(complement),i};
            }
            
                map.put(nums[i],i);

            

        }
        return new int[]{-1,-1};
        
    }
}