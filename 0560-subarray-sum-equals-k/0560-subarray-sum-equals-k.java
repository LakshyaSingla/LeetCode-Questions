class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> mpp = new HashMap<>();
        int sum = 0, count = 0;
        for(int i = 0; i < n; i++){
            sum += nums[i];
            if(sum == k) count += 1;
            int comp = sum - k;
            if(mpp.containsKey(comp)){
                count += mpp.get(comp);
            }
            mpp.put(sum, mpp.getOrDefault(sum, 0) + 1);
        }
        return count;
    }
}