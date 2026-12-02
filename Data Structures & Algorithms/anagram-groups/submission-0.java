class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for(String st : strs){
            char[] ch = st.toCharArray();
            Arrays.sort(ch);
            String ss = new String(ch);
            map.putIfAbsent(ss, new ArrayList<>());
            map.get(ss).add(st);
        }
        return new ArrayList<>(map.values());
    }
}
