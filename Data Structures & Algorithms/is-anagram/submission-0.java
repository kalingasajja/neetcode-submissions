class Solution {
    public boolean isAnagram(String s, String t) {
        int n = s.length(),m=t.length();
        if(n!=m) return false;

        int freq[] = new int[26];
        for(int i=0;i<n;i++){
            int c1 = s.charAt(i)-'a';
            int c2 = t.charAt(i)-'a';
            freq[c1]++;
            freq[c2]--;

        }

        for(int i: freq){
            if(i!=0) return false;
        }
        return true;

    }
}
