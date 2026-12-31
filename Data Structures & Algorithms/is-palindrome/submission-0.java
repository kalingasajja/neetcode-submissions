class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();

        int left = 0;
        int right = s.length()-1;
        while(left<right){
            char c = s.charAt(left);
            char d = s.charAt(right);
            if(!letterOrDigit(c)) {
                left++;
                continue;
                }

            if(!letterOrDigit(d)) {
                right--;
                continue;
            }

            else if(c!=d) return false;
            else {
                left++;
                right--;
            }

        }
        return true;
        
    }

    public boolean letterOrDigit(char c){
        return Character.isLetterOrDigit(c);
    }
}
