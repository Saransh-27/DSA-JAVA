class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        return combinationSumm2(candidates, target, 0, new ArrayList<>());
    }

    public List<List<Integer>> combinationSumm2(int[] candidates, int target, int idx, List<Integer> current) {
        List<List<Integer>> ans = new ArrayList<>();
        if (target == 0) {
            ans.add(new ArrayList<>(current));
            return ans;
        }
        if (idx >= candidates.length || target < 0)
            return ans;
        current.add(candidates[idx]);
        List<List<Integer>> take = combinationSumm2(candidates, target - candidates[idx], idx + 1, current);
        current.removeLast();
        int next = idx + 1;
        while (next < candidates.length && candidates[next] == candidates[idx]) {
            next++;
        }
        List<List<Integer>> reject = combinationSumm2(candidates, target, next, current);
        take.addAll(reject);
        return take;
    }
}