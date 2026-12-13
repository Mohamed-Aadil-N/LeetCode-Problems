class Solution {
    public static List<String> digitcheck(String digits, Map<Integer, Character[]> map) {
        List<String> res = new ArrayList<>();
        if (digits == null || digits.isEmpty()) {
            return res;
        }
        backtrack(digits, 0, new StringBuilder(), map, res);
        return res;
    }

    private static void backtrack(String digits, int index, StringBuilder current,
                                  Map<Integer, Character[]> map, List<String> res) {
        if (index == digits.length()) {
            res.add(current.toString());
            return;
        }

        int digit = digits.charAt(index) - '0';
        for (char ch : map.get(digit)) {
            current.append(ch);
            backtrack(digits, index + 1, current, map, res);
            current.deleteCharAt(current.length() - 1); // backtrack
        }
    }

    public List<String> letterCombinations(String digits) {
        Map<Integer, Character[]> map = new HashMap<>();
        map.put(2, new Character[]{'a', 'b', 'c'});
        map.put(3, new Character[]{'d', 'e', 'f'});
        map.put(4, new Character[]{'g', 'h', 'i'});
        map.put(5, new Character[]{'j', 'k', 'l'});
        map.put(6, new Character[]{'m', 'n', 'o'});
        map.put(7, new Character[]{'p', 'q', 'r', 's'});
        map.put(8, new Character[]{'t', 'u', 'v'});
        map.put(9, new Character[]{'w', 'x', 'y', 'z'});
        return digitcheck(digits, map);
    }
}