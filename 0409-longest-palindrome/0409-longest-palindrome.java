class Solution {
    public int longestPalindrome(String s) {
        Set<Character> set = new HashSet<>();
        int count = 0;
        int n = s.length();
        if(n == 1) return 1;
        for(char c: s.toCharArray()){
            if(!set.contains(c)){
                set.add(c);
            }
            else{
                set.remove(c);
                count = count + 2;
            }
        }
        return set.isEmpty()?count:count+1;
    }
}