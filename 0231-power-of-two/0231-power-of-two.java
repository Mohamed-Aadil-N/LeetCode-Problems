class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n<1) return false;
        for(int i=0 ; i<=30 ; i++){
            int pow  = 1<<i;
            if(pow == n){
                return true;
            }
        }
        return false;
    }
}