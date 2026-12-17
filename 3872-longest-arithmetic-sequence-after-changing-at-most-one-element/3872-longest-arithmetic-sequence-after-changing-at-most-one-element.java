class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] L = new int[n];
        int[] R = new int[n];

        L[0] = 1;
        L[1] = 2;
        int ans = 2;
        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                L[i] = L[i - 1] + 1;
            } else {
                L[i] = 2;
            }
            ans = Math.max(ans, L[i]);
        }

        R[n - 1] = 1;
        R[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            } else {
                R[i] = 2;
            }
        }

        for (int i = 0; i < n; i++) {
            if (i + 1 < n) {
                ans = Math.max(ans, R[i + 1] + 1);
            }
            if (i - 1 >= 0) {
                ans = Math.max(ans, L[i - 1] + 1);
            }
            if (i - 1 >= 0 && i + 1 < n) {
                long spanDiff = (long) nums[i + 1] - nums[i - 1];
                if (spanDiff % 2 == 0) {
                    long d = spanDiff / 2;

                    int leftLen = 1;
                    if (i - 2 >= 0 && (long) nums[i - 1] - nums[i - 2] == d) {
                        leftLen = L[i - 1];
                    }

                    int rightLen = 1;
                    if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) {
                        rightLen = R[i + 1];
                    }

                    ans = Math.max(ans, leftLen + 1 + rightLen);
                }
            }
        }

        return ans;
    }
}