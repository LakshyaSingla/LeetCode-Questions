class Solution {
    void func(int index, List<List<Integer>> ans,List<Integer> curr, int[] nums){
        if(index == nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }

        curr.add(nums[index]);
        func(index + 1, ans, curr, nums);
        curr.remove(curr.size() - 1);
        for(int i = index + 1; i < nums.length; i++){
            if(nums[i] != nums[index]){
                func(i, ans, curr, nums);
                return;
            }
        }
        func(nums.length, ans, curr, nums);
        
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        Arrays.sort(nums);
        func(0, ans, curr, nums);
        return ans;
    }
}