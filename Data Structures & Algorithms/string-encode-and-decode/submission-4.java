class Solution {

    public String encode(List<String> strs) {

        StringBuilder str = new StringBuilder();
        for(String s : strs){
            int n = s.length();
            str.append(""+n);

            str.append('|');
            str.append(s);
            
           
        }

        return str.toString();

    }

    public List<String> decode(String str) {
        List<String> strs = new ArrayList<>();
        int i=0;
        while(i<str.length()){
            int j = i;
            while(str.charAt(j)!='|') j++;

            int n = Integer.parseInt(str.substring(i,j));
            i = j+1;
            
            String s = str.substring(i,i+n);
            i+=n;       
            strs.add(s);
        }
        return strs;


    }
}
