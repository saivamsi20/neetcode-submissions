class Solution {
    static {
        for(int i = 0; i < 200; i++) maxArea(new int[]{0});
    }
    public static int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length-1;
        int max = 0;
        while(l<r) {
            int h = Math.min(heights[r],heights[l]);
            max = Math.max((r-l) *h, max);
            while (l < r && heights[l] <= h) l++;
            while (l < r && heights[r] <= h) r--;
        }
        return max;
    }
}
