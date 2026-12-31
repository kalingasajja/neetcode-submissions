class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String,List<String>> map = Arrays
        .stream(strs)
        .collect(
            Collectors.groupingBy((str) -> {
                char arr[] = str.toCharArray();
                Arrays.sort(arr);
                return new String(arr);
            },
            Collectors.toList()
            )
        );

        List<List<String>> ans = map.values().stream()
        .toList();

      return ans;
        
    }
}
