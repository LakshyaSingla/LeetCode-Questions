class Solution {
    void func(int[] candidates, int target, List<List<Integer>> ans, List<Integer> combo, int index){
        if(target == 0){
            ans.add(new ArrayList<>(combo));
            return;
        }
        if(target < 0 || index == candidates.length) return;

        combo.add(candidates[index]);
        func(candidates, target - candidates[index], ans, combo, index);
        combo.remove(combo.size() - 1);
        func(candidates, target, ans, combo, index + 1);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> combo = new ArrayList<>();
        func(candidates, target, ans, combo, 0);
        return ans;
    }
}