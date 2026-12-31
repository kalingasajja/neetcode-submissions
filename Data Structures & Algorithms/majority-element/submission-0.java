class Solution {
    public int majorityElement(int[] nums) {

        int n = nums.length;

        int cand = -1,count = 0;

        for(int num : nums){
            if(count==0) {
                count++;
                cand = num;
            }
            else if(num==cand) count++;
            else count--;
        }

        count = 0;
        for(int num: nums) {
            if(num==cand) count++;

        }

        return (count>n/2)? cand: -1;
        
    }
}