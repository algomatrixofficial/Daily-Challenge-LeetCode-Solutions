class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();
        int n = s.length();
        int m = p.length();
        if (n < m) return res;
        int[] need = new int[26];
        int[] win = new int[26];
        for (int i = 0; i < m; i++) {
            need[p.charAt(i) - 'a']++;
            win[s.charAt(i) - 'a']++;
        }
        if (Arrays.equals(need, win)) res.add(0);
        for (int i = m; i < n; i++) {
            win[s.charAt(i) - 'a']++;
            win[s.charAt(i - m) - 'a']--;
            if (Arrays.equals(need, win)) res.add(i - m + 1);
        }
        return res;
    }
}