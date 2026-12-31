class Solution {
    public int lengthOfLongestSubstring(String s) {

       
        int start = 0;
        Queue<Character> list = new LinkedList<>();
        int maxlen = 0;


        for(int right=0;right<s.length();right++){
               char c = s.charAt(right);
               while(list.contains(c)){
                
                list.poll();
                start++;
               


               }
               
              maxlen = Math.max(maxlen,right-start+1);
               list.add(c);


        }
        return maxlen;
        
    }
}
