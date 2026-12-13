class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] arr1 = new int[n];
        int[] arr2 = new int[n];
        int[] res = new int[2 * n];
        int j = 0;

        for (int i = 0; i < n; i++) {
            arr1[i] = nums[i];
        }
        for (int i = n; i < 2 * n; i++) {
            arr2[j] = nums[i];
            j++;
        }

        for (int i = 0; i < 2 * n; i++) {
            if (i % 2 == 0) {
                res[i] = arr1[i / 2];
            } else {
                res[i] = arr2[i / 2];
            }
        }
        return res;
    }
}