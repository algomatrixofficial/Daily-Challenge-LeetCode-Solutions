class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        Arrays.sort(potions);
        int m = potions.length;
        int[] result = new int[spells.length];
        for (int i = 0; i < spells.length; i++) {
            int lo = 0, hi = m;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if ((long) spells[i] * potions[mid] >= success) hi = mid;
                else lo = mid + 1;
            }
            result[i] = m - lo;
        }
        return result;
    }
}