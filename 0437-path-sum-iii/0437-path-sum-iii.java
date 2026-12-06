class Solution {
    Map<Long, Integer> prefixCount = new HashMap<>();
    int count = 0;

    public int pathSum(TreeNode root, int targetSum) {
        prefixCount.put(0L, 1);
        dfs(root, 0L, targetSum);
        return count;
    }

    void dfs(TreeNode node, long sum, int target) {
        if (node == null) return;
        sum += node.val;
        count += prefixCount.getOrDefault(sum - target, 0);
        prefixCount.merge(sum, 1, Integer::sum);
        dfs(node.left, sum, target);
        dfs(node.right, sum, target);
        prefixCount.merge(sum, -1, Integer::sum);
    }
}