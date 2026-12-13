class Solution {
    void isValid(int[] candidates, int target, List<List<Integer>> ans, List<Integer> path, int index){
        if(target == 0){
            ans.add(new ArrayList<>(path));
            return;
        }
        if(target < 0 || index == candidates.length) return;

        path.add(candidates[index]);
        isValid(candidates, target - candidates[index], ans, path, index + 1);
        path.remove(path.size() - 1);
        for(int i = index + 1; i < candidates.length; i++){
            if(candidates[i] != candidates[index]){
                isValid(candidates, target, ans, path, i);
                return;
            }
        }
        isValid(candidates, target, ans, path, candidates.length);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        Arrays.sort(candidates);
        isValid(candidates, target, ans, path, 0);
        return ans;
    }
}