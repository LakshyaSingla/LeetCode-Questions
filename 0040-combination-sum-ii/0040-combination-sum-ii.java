class Solution {
    void func(int[] candidates, int target, List<List<Integer>> ans, List<Integer> curr, int i){
        if(i == candidates.length && target == 0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(target < 0 || i == candidates.length) return;

        curr.add(candidates[i]);
        func(candidates, target - candidates[i], ans, curr, i + 1);
        curr.remove(curr.size() - 1);
        for(int j = i + 1; j < candidates.length; j++){
            if(candidates[j] != candidates[i]){
                func(candidates, target, ans, curr, j);
                return;
            }
        }
        func(candidates, target, ans, curr, candidates.length);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        Arrays.sort(candidates);
        func(candidates, target, ans, curr, 0);
        return ans;
    }
}