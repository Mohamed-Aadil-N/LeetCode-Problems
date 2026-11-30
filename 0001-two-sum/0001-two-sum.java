class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> Map = new HashMap<>();
        int[] res = new int[2];
        int k = 0;
        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (Map.containsKey(diff)) {
                res[k++] = Map.get(diff);
                res[k] = i;
                break;
            }
            Map.put(nums[i], i);
        }
        return res;
    }
}