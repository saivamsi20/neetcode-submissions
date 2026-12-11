class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;
        for(int pile : piles){
            high = Math.max(high, pile);
        }
        while(low<high){
            int mid = low + (high - low) / 2;
            long count = 0;
            for (int p : piles){
                count += (p + mid - 1) / mid;
            }
            if(count > h){
                low = mid + 1;
            }else{
                high = mid;
            }
        }
        return low;
    }
}
