class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> map = new HashMap<>();
        String[] res = new String[arr.length];
        int i=0;
        for(String ar : arr){
            map.merge(ar,1,Integer::sum);
        }
        for(String ar : arr){
            if(map.get(ar) == 1 ){
                res[i++] = ar;
            }
        }
        System.out.println(Arrays.toString(res));
        return res[k-1] != null ? res[k-1]:"";
    }
}