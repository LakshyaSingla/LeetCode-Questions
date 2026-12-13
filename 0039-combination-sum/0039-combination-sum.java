class Solution {
    void list(int[] candidates, int target, List<List<Integer>> ans, List<Integer> path, int index){
        if(target == 0){
            ans.add(new ArrayList<>(path));
            return;
        }
        if(target < 0 || index == candidates.length) return;
        path.add(candidates[index]);
        list(candidates, target - candidates[index], ans, path, index);
        path.remove(path.size() - 1);
        list(candidates, target, ans, path, index + 1);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        list(candidates, target, ans, path, 0);
        return ans;
    }
}