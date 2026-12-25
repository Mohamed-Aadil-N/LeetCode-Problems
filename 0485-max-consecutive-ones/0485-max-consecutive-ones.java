class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int Max = 0;
        int count = 0;
        for(int num : nums){
            if(num == 0){
                Max = Math.max(Max,count);
                count = 0;
            }
            else count++;
        }
        Max = Math.max(Max,count);
        return Max;
    }
}