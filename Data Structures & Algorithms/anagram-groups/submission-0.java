class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, ArrayList<String>> map = new HashMap<>();
        for(String str: strs){
            
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String stri = new String(chars);
            map.computeIfAbsent(stri, k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(map.values());
    }
}
