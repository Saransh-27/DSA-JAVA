class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        return combinationSumm(candidates, target, 0, new ArrayList<>());
    }

    public List<List<Integer>> combinationSumm(int[] candidates, int target, int idx, List<Integer> list){
        List<List<Integer>> ans = new ArrayList<>();
        if(target == 0){
            ans.add(new ArrayList<>(list));
            return ans;
        }
        if(idx >= candidates.length || target < 0) return ans;
        list.add(candidates[idx]);
        List<List<Integer>> sameIdx = combinationSumm(candidates, target-candidates[idx], idx, list);
        list.removeLast();
        List<List<Integer>> nextIdx = combinationSumm(candidates, target, idx+1, list);
        sameIdx.addAll(nextIdx);
        return sameIdx;
    }
}