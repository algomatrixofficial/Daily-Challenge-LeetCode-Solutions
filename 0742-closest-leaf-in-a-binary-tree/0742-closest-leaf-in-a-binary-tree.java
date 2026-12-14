class Solution {
    public int findClosestLeaf(TreeNode root, int k) {
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        Queue<TreeNode> queue = new LinkedList<>();

        markParents(root, null, parent);

        TreeNode target = findTarget(root, k);
        queue.offer(target);

        Set<TreeNode> visited = new HashSet<>();
        visited.add(target);

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();

                if (node.left == null && node.right == null) {
                    return node.val;
                }

                if (node.left != null && visited.add(node.left)) {
                    queue.offer(node.left);
                }

                if (node.right != null && visited.add(node.right)) {
                    queue.offer(node.right);
                }

                TreeNode p = parent.get(node);
                if (p != null && visited.add(p)) {
                    queue.offer(p);
                }
            }
        }

        return -1;
    }

    public void markParents(TreeNode node, TreeNode p, Map<TreeNode, TreeNode> parent) {
        if (node == null) {
            return;
        }

        parent.put(node, p);
        markParents(node.left, node, parent);
        markParents(node.right, node, parent);
    }

    public TreeNode findTarget(TreeNode node, int k) {
        if (node == null || node.val == k) {
            return node;
        }

        TreeNode left = findTarget(node.left, k);

        if (left != null) {
            return left;
        }

        return findTarget(node.right, k);
    }
}