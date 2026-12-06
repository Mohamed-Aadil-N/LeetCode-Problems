class Solution {
    public static boolean check(Map<Character,Integer> need,Map<Character,Integer> window){
        if (need.size() != window.size()) {
            return false;
        }
        for(char a : need.keySet()){
            if(!(need.get(a)<=window.get(a))){
                return false;
            }
        }
        return true;
    }
    public String minWindow(String s2, String s1) {
        String res = "";
        if(s2.length()<s1.length()) return res;
        Map<Character,Integer> need = new HashMap<>();
        Map<Character,Integer> window = new HashMap<>();
        char[] goal = s1.toCharArray();
        char[] findgoal = s2.toCharArray();
        int right = 0;
        int left = 0;
        int minlength = Integer.MAX_VALUE;
        int len = 0;
        for(char i : goal){
            need.merge(i,1,Integer::sum);
        }
        for(char i : findgoal){
            right++;
            if(need.containsKey(i)){
                window.put(i,window.getOrDefault(i,0)+1);
            }
            while(check(need,window)){
                len = right-left;
                if(len<minlength){
                    minlength = len;
                    res = s2.substring(left,right);
                }
                char leftChar = s2.charAt(left);
                if (need.containsKey(leftChar)) {
                    window.put(leftChar, window.get(leftChar) - 1);
                }
                left++;
            }
        }
        return res;
    }
}