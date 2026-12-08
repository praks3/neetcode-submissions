class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxRate = 0;

        for (int pile : piles) {
            maxRate = Math.max(pile, maxRate);
        }

        int left = 1, right = maxRate;
        int ans = maxRate;

        while (left <= right) {
            long res = 0;
            int mid = left + (right - left) / 2;
            for (int pile : piles) {
                res += (int) Math.ceil((double) pile / mid);
            }
            if (res <= h) {
                ans = mid;
                right = mid - 1;
            } else
                left = mid + 1;
        }
        return ans;
    }
}
