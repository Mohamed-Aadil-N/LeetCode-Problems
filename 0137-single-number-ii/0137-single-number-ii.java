class Solution {
    public int singleNumber(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int num : nums){
            map.merge(num,1,Integer::sum);
        }
        for(int i : map.keySet()){
            if(map.get(i) == 1) return i;
        }
        return -1;
    }
}