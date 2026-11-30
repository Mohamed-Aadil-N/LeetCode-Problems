class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        Map<Character, Integer> Map1 = new HashMap<>();
        Map<Character, Integer> Map2 = new HashMap<>();
        int n = s1.length();
        int m = s2.length();
        int k = s3.length();
        if (k != (n + m)) return false;

        for (char letter : s1.toCharArray()) {
            Map1.put(letter, Map1.getOrDefault(letter, 0) + 1);
        }
        for (char letter : s2.toCharArray()) {
            Map2.put(letter, Map2.getOrDefault(letter, 0) + 1);
        }
        for (char letter : s3.toCharArray()) {
            if (Map1.getOrDefault(letter, 0) > 0) {
                Map1.put(letter, Map1.get(letter) - 1);
            } else if (Map2.getOrDefault(letter, 0) > 0) {
                Map2.put(letter, Map2.get(letter) - 1);
            } else {
                return false;
            }
        }

        Boolean[][] memo = new Boolean[n + 1][m + 1];
        return checkOrder(s1, s2, s3, 0, 0, memo);
    }

    private boolean checkOrder(String s1, String s2, String s3, int i, int j, Boolean[][] memo) {
        if (i == s1.length() && j == s2.length()) {
            return true;
        }
        if (memo[i][j] != null) {
            return memo[i][j];
        }

        boolean valid = false;
        if (i < s1.length() && s1.charAt(i) == s3.charAt(i + j)) {
            valid = checkOrder(s1, s2, s3, i + 1, j, memo);
        }
        if (!valid && j < s2.length() && s2.charAt(j) == s3.charAt(i + j)) {
            valid = checkOrder(s1, s2, s3, i, j + 1, memo);
        }

        memo[i][j] = valid;
        return valid;
    }
}
