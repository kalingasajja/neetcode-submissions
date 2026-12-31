class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        int visited[] = new int[n+1];
        for(int num: nums){
            if(num>0 && num<=n) visited[num-1]=1;

        }

        for(int i=0;i<=n;i++){
            if(visited[i]==0) return i+1;
        }
        return n+1;
        
    }
}