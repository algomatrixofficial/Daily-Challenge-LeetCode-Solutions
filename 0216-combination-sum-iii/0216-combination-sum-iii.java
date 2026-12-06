class Solution {
    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> combinationSum3(int k, int n) {
        backtrack(1, k, n, new ArrayList<>());
        return result;
    }

    void backtrack(int start, int k, int remain, List<Integer> current) {
        if (current.size() == k) {
            if (remain == 0) result.add(new ArrayList<>(current));
            return;
        }
        for (int num = start; num <= 9 && num <= remain; num++) {
            current.add(num);
            backtrack(num + 1, k, remain - num, current);
            current.remove(current.size() - 1);
        }
    }
}