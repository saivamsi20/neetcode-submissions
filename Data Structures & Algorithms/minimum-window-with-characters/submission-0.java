class Solution {
    public String minWindow(String s, String t) {
        int[] need = new int[128];
        for(char c : t.toCharArray()) need[c]++;
        int missing = t.length(), best = Integer.MAX_VALUE, start = 0, left = 0;
        for(int r = 0; r < s.length(); r++){
            if(need[s.charAt(r)]-- > 0) missing--;
            while(missing == 0){
                if(r - left + 1 < best) {
                    best = r - left + 1;
                    start = left;
                }
                if(++need[s.charAt(left)] > 0) missing++;
                left++;
            }
        }
        return best == Integer.MAX_VALUE ? "" : s.substring(start, start + best);
    }
}
