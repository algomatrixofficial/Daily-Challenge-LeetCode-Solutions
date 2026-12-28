class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                diff[Math.max(0, i - lights[i])]++;
                diff[Math.min(n - 1, i + lights[i]) + 1]--;
            }
        }
        boolean[] lit = new boolean[n];
        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur += diff[i];
            lit[i] = cur > 0;
        }
        int ans = 0, i = 0;
        while (i < n) {
            if (lit[i]) {
                i++;
                continue;
            }
            ans++;
            i += 3;
        }
        return ans;
    }
}