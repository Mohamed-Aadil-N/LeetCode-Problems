class Solution {
    public int subsetXORSum(int[] nums) {
        return backtrack(nums, 0, 0);
    }

    private int backtrack(int[] nums, int index, int currentXor) {
        // Base case: all elements decided, return this subset's XOR total
        if (index == nums.length) {
            return currentXor;
        }

        // Choice 1: Include nums[index] in the subset
        int include = backtrack(nums, index + 1, currentXor ^ nums[index]);

        // Choice 2: Exclude nums[index] from the subset
        int exclude = backtrack(nums, index + 1, currentXor);

        return include + exclude;
    }
}