class Solution {
    public int maxProduct(int[] nums) {
        int suffix = 1, prefix = 1;
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            prefix *= nums[i];
            suffix *= nums[nums.length - 1 - i];

            max = Math.max(prefix, Math.max(max, suffix));
            if(prefix == 0) prefix = 1;
            if(suffix == 0) suffix = 1;
        }
        return max;
    }
}