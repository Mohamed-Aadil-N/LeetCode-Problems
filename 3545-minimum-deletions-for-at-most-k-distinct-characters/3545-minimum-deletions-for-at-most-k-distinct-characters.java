class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> map = new HashMap<>();
        int ogn = s.length();
        for(int i=0 ; i<ogn ; i++){
              map.merge(s.charAt(i),1,Integer :: sum);
        }
        int count = map.size();
        int[] freArr = new int[count];
        int i=0;
        for(char fre : map.keySet()){
            freArr[i++] = map.get(fre);
        }
        Arrays.sort(freArr);
        if((count - k) <= 0) return 0;
        int res=0;
        for(int j=0 ; (count-k) > j ; j++){
            res = res + freArr[j];
        }
        return res;
    }
}