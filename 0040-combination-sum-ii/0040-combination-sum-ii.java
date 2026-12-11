class Solution {
    void func(int[] candidates, int target, int index, List<Integer> curr, List<List<Integer>> ans){
        if(target == 0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(target < 0 || index == candidates.length) return;

        curr.add(candidates[index]);
        func(candidates, target - candidates[index], index + 1, curr, ans);
        curr.remove(curr.size() - 1);
        for(int i = index + 1; i < candidates.length; i++){
            if(candidates[i] != candidates[index]){
                func(candidates, target, i, curr, ans);
                break;
            }
        }
        func(candidates, target, candidates.length, curr, ans);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        Arrays.sort(candidates);
        func(candidates, target, 0, curr, ans);
        return ans;
    }
}