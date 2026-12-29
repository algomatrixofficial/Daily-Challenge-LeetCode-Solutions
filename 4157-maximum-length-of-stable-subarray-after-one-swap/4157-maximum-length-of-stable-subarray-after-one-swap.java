class Solution {
    public int maxLengthSubarray(int[] nums) {
        int n = nums.length;
        long[] a = new long[n];
        Map<Long, Integer> first = new HashMap<>(), last = new HashMap<>();
        for (int i = 0; i < n; i++) {
            a[i] = nums[i];
            first.putIfAbsent(a[i], i);
            last.put(a[i], i);
        }
        int[] left = new int[n], right = new int[n];
        int best = 1;
        for (int i = 0; i < n; i++) {
            left[i] = i > 0 && ok(a[i], a[i - 1]) ? left[i - 1] + 1 : 1;
            best = Math.max(best, left[i]);
        }
        for (int i = n - 1; i >= 0; i--) {
            right[i] = i < n - 1 && ok(a[i], a[i + 1]) ? right[i + 1] + 1 : 1;
        }
        for (int p = 0; p < n; p++) {
            boolean bad = (p > 0 && !ok(a[p], a[p - 1])) || (p < n - 1 && !ok(a[p], a[p + 1]));
            if (!bad) continue;
            for (int q = p - 1; q <= p + 1; q += 2) {
                if (q < 0 || q >= n) continue;
                for (long v = a[q] - 1; v <= a[q] + 1; v++) {
                    Integer f = first.get(v);
                    if (f == null) continue;
                    int l = last.get(v);
                    int s = p > 0 && ok(v, a[p - 1]) ? p - left[p - 1] : p;
                    int e = p < n - 1 && ok(v, a[p + 1]) ? p + right[p + 1] : p;
                    if (f < s || l > e) {
                        best = Math.max(best, e - s + 1);
                    } else {
                        if (f < p) best = Math.max(best, e - f);
                        if (l > p) best = Math.max(best, l - s);
                    }
                }
            }
            if (p < n - 1) {
                int end = Math.min(n - 1, p + right[p + 1] + 1);
                for (int j = p + 1; j <= end; j++) {
                    best = Math.max(best, both(a, left, right, p, j));
                }
            }
            if (p > 0) {
                int start = Math.max(0, p - left[p - 1] - 1);
                for (int j = start; j < p; j++) {
                    best = Math.max(best, both(a, left, right, j, p));
                }
            }
        }
        return best;
    }

    int both(long[] a, int[] left, int[] right, int i, int j) {
        if (j == i + 1) {
            if (!ok(a[i], a[j])) return 0;
        } else if (!ok(a[j], a[i + 1]) || !ok(a[i], a[j - 1])) {
            return 0;
        }
        int len = j - i + 1;
        if (i > 0 && ok(a[j], a[i - 1])) len += left[i - 1];
        if (j < a.length - 1 && ok(a[i], a[j + 1])) len += right[j + 1];
        return len;
    }

    boolean ok(long x, long y) {
        return Math.abs(x - y) <= 1;
    }
}