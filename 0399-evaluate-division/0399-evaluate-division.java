import java.util.*;

class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, Map<String, Double>> graph = new HashMap<>();

        for (int i = 0; i < equations.size(); i++) {
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);
            double v = values[i];

            graph.putIfAbsent(a, new HashMap<>());
            graph.putIfAbsent(b, new HashMap<>());

            graph.get(a).put(b, v);
            graph.get(b).put(a, 1.0 / v);
        }

        double[] res = new double[queries.size()];

        for (int i = 0; i < queries.size(); i++) {
            String start = queries.get(i).get(0);
            String end = queries.get(i).get(1);

            if (!graph.containsKey(start) || !graph.containsKey(end)) {
                res[i] = -1.0;
            } else if (start.equals(end)) {
                res[i] = 1.0;
            } else {
                res[i] = dfs(graph, start, end, new HashSet<>());
            }
        }

        return res;
    }

    double dfs(Map<String, Map<String, Double>> graph, String cur, String target, Set<String> visited) {
        visited.add(cur);

        if (graph.get(cur).containsKey(target)) {
            return graph.get(cur).get(target);
        }

        for (String next : graph.get(cur).keySet()) {
            if (!visited.contains(next)) {
                double val = dfs(graph, next, target, visited);
                if (val != -1.0) {
                    return val * graph.get(cur).get(next);
                }
            }
        }

        return -1.0;
    }
}