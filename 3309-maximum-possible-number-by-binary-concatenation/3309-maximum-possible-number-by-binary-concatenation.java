class Solution {
    public int maxGoodNumber(int[] nums) {
        String b0 = Integer.toBinaryString(nums[0]);
        String b1 = Integer.toBinaryString(nums[1]);
        String b2 = Integer.toBinaryString(nums[2]);

        int p1 = Integer.parseInt(b0 + b1 + b2, 2);
        int p2 = Integer.parseInt(b0 + b2 + b1, 2);
        int p3 = Integer.parseInt(b1 + b0 + b2, 2);
        int p4 = Integer.parseInt(b1 + b2 + b0, 2);
        int p5 = Integer.parseInt(b2 + b0 + b1, 2);
        int p6 = Integer.parseInt(b2 + b1 + b0, 2);

        return Math.max(
            Math.max(p1, p2),
            Math.max(Math.max(p3, p4), Math.max(p5, p6))
        );
    }
}