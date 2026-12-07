class Solution {
    public String longestDiverseString(int a, int b, int c) {
        Map<Character,Integer> map = new HashMap<>();
        map.put('a',a);
        map.put('b',b);
        map.put('c',c);
        char[] res = new char[a+b+c+1];
        int i = 0;
        while(true){
            char First = ' ';
            int Firstmax = 0;
            char Second = ' ';
            int Secondmax = 0;
            for(Map.Entry<Character,Integer> entry : map.entrySet()){
                if(entry.getValue()>Firstmax){
                    Second = First;
                    Secondmax = Firstmax;
                    First = entry.getKey();
                    Firstmax = entry.getValue();
                }
                else if(entry.getValue()>Secondmax){
                    Second = entry.getKey();
                    Secondmax = entry.getValue();
                }
            }
                if (Firstmax == 0) break;

            if(i>=2 && res[i-1]==First && res[i-2]==First){
                if (Secondmax == 0) {
                    break;
                }
                res[i] = Second;
                Secondmax = Secondmax - 1;
                map.put(Second,map.get(Second)-1);
                i++;
            }
            else{
                res[i] = First;
                Firstmax = Firstmax - 1;
                map.put(First,map.get(First)-1);
                i++;
            }
        }
        String result = new String(res,0,i);
        return result;
    }
}