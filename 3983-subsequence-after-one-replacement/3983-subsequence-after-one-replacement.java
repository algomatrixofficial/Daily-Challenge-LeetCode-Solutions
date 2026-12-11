class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int[] pre = new int[n + 1];
        int j = 0;
        pre[0] = 0;
        for (int i = 0; i < n; i++) {
            if (pre[i] > m) {
                pre[i + 1] = m + 1;
                continue;
            }
            j = pre[i];
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            pre[i + 1] = j < m ? j + 1 : m + 1;
        }
        if (pre[n] <= m) return true;
        int[] suf = new int[n + 1];
        suf[n] = m;
        for (int i = n - 1; i >= 0; i--) {
            if (suf[i + 1] < 0) {
                suf[i] = -1;
                continue;
            }
            j = suf[i + 1] - 1;
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            suf[i] = j;
        }
        for (int i = 0; i < n; i++) {
            if (pre[i] <= m && suf[i + 1] >= 0 && pre[i] < suf[i + 1]) return true;
        }
        return false;
    }
}