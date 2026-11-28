class Solution {
    public int searchInsert(int[] nums, int target) {
        int l = 0;
        int r = nums.length-1;
        int mid = 0;
        while(l<=r){
            mid = l + (r-l)/2;
            if(nums[mid] == target){
                return mid;
            }
            else if(target>nums[mid]){
                l = mid + 1;
            }
            else{
                r = mid - 1;
            }
        }
        //if(nums[mid]>target)
        return l;
        //return (nums[mid]<target && nums[mid+1]<target)?mid+2:mid+1;
    }
}