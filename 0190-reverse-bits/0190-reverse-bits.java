class Solution {
    public int reverseBits(int n) {
        int res = 0;
        for(int i=0 ; i<32 ; i++){
            res = res<<1;
            int lastdigit = n & 1;
            if(lastdigit == 1){
                res = res | 1;
            }
            n = n>>>1;
        }
        return res;
    }
}