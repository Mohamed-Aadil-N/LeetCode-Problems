class Solution {
    public boolean isPalindrome(int x) {
        String og = Integer.toString(x);
        String rog = new StringBuilder(og).reverse().toString();
        if(og.equals(rog)) return true;
        return false;
    }
}