class Solution {
    public static char[] shift(int index,char a,char b,char[] alphabet, char[] letters){
        int wordindex = 0;
        for(int i=0 ; i<26 ; i++){
            if(alphabet[i] == a){
                wordindex = i;
                break;
            }
        }
        letters[index+1] = alphabet[wordindex+Character.getNumericValue(b)];
        return letters;
    }
    public String replaceDigits(String s) {
        int n = s.length();
        char[] letters = s.toCharArray();
        char[] alphabet = {'a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'};
        for(int i=0 ; i<n-1 ; i=i+2){
            shift(i,letters[i],letters[i+1],alphabet,letters);
        }
        return new String(letters);
    }
}