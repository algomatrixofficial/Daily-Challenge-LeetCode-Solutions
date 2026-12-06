class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        
        for (int[] pair : pairs) {
            graph.computeIfAbsent(pair[0], k -> new ArrayDeque<>()).add(pair[1]);
            out.put(pair[0], out.getOrDefault(pair[0], 0) + 1);
            in.put(pair[1], in.getOrDefault(pair[1], 0) + 1);
        }
        
        int start = pairs[0][0];
        for (int node : graph.keySet()) {
            if (out.getOrDefault(node,0) - in.getOrDefault(node,0) == 1) {
                start = node;
                break;
            }
        }
        
        List<int[]> res = new ArrayList<>();
        dfs(graph, start, res);
        Collections.reverse(res);
        return res.toArray(new int[0][]);
    }
    
    private void dfs(Map<Integer, Deque<Integer>> graph, int u, List<int[]> res) {
        Deque<Integer> stack = graph.getOrDefault(u, new ArrayDeque<>());
        while (!stack.isEmpty()) {
            int v = stack.pollFirst();
            dfs(graph, v, res);
            res.add(new int[]{u, v});
        }
    }
}
