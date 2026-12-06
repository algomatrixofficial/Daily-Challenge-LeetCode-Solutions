class Solution {
    int index = 0;

    public TreeNode str2tree(String s) {
        if (s == null || s.isEmpty()) {
            return null;
        }

        index = 0;
        return buildTree(s);
    }

    public TreeNode buildTree(String s) {
        int sign = 1;

        if (s.charAt(index) == '-') {
            sign = -1;
            index++;
        }

        int num = 0;

        while (index < s.length() && Character.isDigit(s.charAt(index))) {
            num = num * 10 + (s.charAt(index) - '0');
            index++;
        }

        TreeNode node = new TreeNode(num * sign);

        if (index < s.length() && s.charAt(index) == '(') {
            index++;
            node.left = buildTree(s);
            index++;
        }

        if (index < s.length() && s.charAt(index) == '(') {
            index++;
            node.right = buildTree(s);
            index++;
        }

        return node;
    }
}