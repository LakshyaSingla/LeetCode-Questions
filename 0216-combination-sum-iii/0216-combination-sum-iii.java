class Solution {
    void func(int k, int n, List<List<Integer>> ans, List<Integer> curr, int index){
        if(n == 0 && curr.size() == k){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(n < 0 || curr.size() >= k) return;

        for(int i = index; i <= 9; i++){
            if(i > n ) break;
            curr.add(i);
            func(k , n - i, ans, curr, i + 1);
            curr.remove(curr.size() - 1);
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        func(k, n, ans, curr, 1);
        return ans;
    }
}