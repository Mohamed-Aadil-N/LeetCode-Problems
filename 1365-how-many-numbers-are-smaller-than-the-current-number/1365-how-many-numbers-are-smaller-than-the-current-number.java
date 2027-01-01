class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int i = 0;
        int count = 0;
        int[] res = new int[nums.length];
        for(int num : nums){
            for(int checknum : nums){
                if(num > checknum){
                    count++;
                }
            }
            res[i++] = count;
            count = 0;
        }
        return res;
    }
}