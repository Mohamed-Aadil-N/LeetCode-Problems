class Solution {
    public static List<List<Integer>> backtracking(int[] nums, int index,
                                                    List<List<Integer>> res,
                                                    List<Integer> target) {
        if (index == nums.length) {
            res.add(new ArrayList<>(target));
            return res;
        }

        target.add(nums[index]);
        backtracking(nums, index + 1, res, target);
        target.remove(target.size() - 1);

        backtracking(nums, index + 1, res, target);
        return res;
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        return backtracking(nums, 0, res, new ArrayList<>());
    }
}