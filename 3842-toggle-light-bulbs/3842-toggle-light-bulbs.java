class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer,Integer> map = new HashMap<>();
        List<Integer> res = new ArrayList<>();
        for(int bulb : bulbs){
            map.merge(bulb,1,Integer::sum);
        }
        for(int bulb : map.keySet()){
            if(map.get(bulb) % 2 != 0){
                res.add(bulb);
            }
        }
        Collections.sort(res);
        return res;
    }
}