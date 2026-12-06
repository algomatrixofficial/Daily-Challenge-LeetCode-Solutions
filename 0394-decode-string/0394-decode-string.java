class Solution {
    public String decodeString(String s) {
        return helper(s, new int[]{0});
    }

    private String helper(String s, int[] i) {
        StringBuilder res = new StringBuilder();
        int num = 0;
        while (i[0] < s.length()) {
            char c = s.charAt(i[0]++);
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '[') {
                String sub = helper(s, i);
                while (num-- > 0) res.append(sub);
                num = 0;
            } else if (c == ']') {
                break;
            } else {
                res.append(c);
            }
        }
        return res.toString();
    }
}