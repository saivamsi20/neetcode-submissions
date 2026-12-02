class Solution {
    public static boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        int[] anagram = new int[26];
        for(char ch:s.toCharArray()){
            anagram[ch - 'a']++;
        }
        for(char ch:t.toCharArray()){
            anagram[ch - 'a']--;
        }
        for(int num : anagram){
            if(num!=0)return false;
        }
        return true;
    }
}
