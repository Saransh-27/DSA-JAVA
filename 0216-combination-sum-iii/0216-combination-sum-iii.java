class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        return combinationSumm3(k, n, 1, new ArrayList<>());
    }

    public List<List<Integer>> combinationSumm3(int k, int target, int num, List<Integer> current) {
        List<List<Integer>> ans = new ArrayList<>();
        if (target == 0 && k == 0) {
            ans.add(new ArrayList<>(current));
            return ans;
        }
        if (num > 9 || (target != 0 && k == 0))
            return ans;
        current.add(num);
        List<List<Integer>> take = combinationSumm3(k - 1, target - num, num + 1, current);
        current.removeLast();
        List<List<Integer>> reject = combinationSumm3(k, target, num + 1, current);
        take.addAll(reject);
        return take;
    }
}