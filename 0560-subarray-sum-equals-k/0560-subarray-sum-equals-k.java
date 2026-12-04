class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int count = 0;
        int cursum  = 0;
        for(int num : nums){
            cursum = cursum + num;
            if(map.containsKey(cursum-k)){
                count = count + map.get(cursum-k);
            }
            if(map.containsKey(cursum)){
                map.put(cursum,map.get(cursum)+1);
            }
            else{
                map.put(cursum,1);
            }
        }
        return count;
    }
}