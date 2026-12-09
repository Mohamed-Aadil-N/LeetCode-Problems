class Solution {
    public static int[][] dfs(int[][] image, int sr, int sc, int oldColor, int color) {
        image[sr][sc] = color;

        if (sr - 1 >= 0 && image[sr - 1][sc] == oldColor) {
            dfs(image, sr - 1, sc, oldColor, color);
        }
        if (sc - 1 >= 0 && image[sr][sc - 1] == oldColor) {
            dfs(image, sr, sc - 1, oldColor, color);
        }
        if (sr + 1 < image.length && image[sr + 1][sc] == oldColor) {
            dfs(image, sr + 1, sc, oldColor, color);
        }
        if (sc + 1 < image[0].length && image[sr][sc + 1] == oldColor) {
            dfs(image, sr, sc + 1, oldColor, color);
        }
        return image;
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int oldColor = image[sr][sc];
        if (oldColor == color) return image;
        return dfs(image, sr, sc, oldColor, color);
    }
}