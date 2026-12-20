class Solution {
    void func(int[] candidates, int target, List<List<Integer>> ans, List<Integer> curr, int i){
        if(i == candidates.length && target == 0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(target < 0 || i == candidates.length) return;
        curr.add(candidates[i]);
        func(candidates, target - candidates[i], ans, curr, i);
        curr.remove(curr.size() - 1);
        func(candidates, target, ans, curr, i + 1);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        func(candidates, target, ans, curr, 0);
        return ans;
    }
}