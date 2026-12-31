class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();
        for(int num : nums) set.add(num);
        
        int ans = 0;

        for(int num: set){
            if(!set.contains(num-1)){
                int len = 1;
                int next = num+1;
                while(set.contains(next)){
                    next++;
                    len++;

                }
                ans = Math.max(ans,len);
            }
        }
        return ans;
        
        
    }
}
