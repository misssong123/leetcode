package com.meng.oneday.leetcode.editor.cn;

class ImageSmoother661 {
    /**
     * 解答成功:
     * 	执行耗时:6 ms,击败了77.19% 的Java用户
     * 	内存消耗:47.4 MB,击败了7.02% 的Java用户
     */
    private int[][] dir = {{0,1}, {0,-1}, {1,0}, {-1,0}, {1,1}, {1,-1}, {-1,1}, {-1,-1}};
    public int[][] imageSmoother661(int[][] img) {
        int m = img.length, n = img[0].length;
        int[][] res = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int cnt = 1,sum = img[i][j];
                for (int[] ints : dir) {
                    int x = i + ints[0],y = j + ints[1];
                    if (x >= 0 && x < m && y >= 0 && y < n){
                        cnt ++;
                        sum += img[x][y];
                    }
                }
                res[i][j] = sum / cnt;
            }
        }
        return res;
    }

    /**
     * 解答成功:
     * 	执行耗时:6 ms,击败了77.19% 的Java用户
     * 	内存消耗:47.1 MB,击败了38.60% 的Java用户
     * @param img
     * @return
     */
    public int[][] imageSmoother(int[][] img) {
        int m = img.length, n = img[0].length;
        int[][] ret = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int num = 0, sum = 0;
                for (int x = i - 1; x <= i + 1; x++) {
                    for (int y = j - 1; y <= j + 1; y++) {
                        if (x >= 0 && x < m && y >= 0 && y < n) {
                            num++;
                            sum += img[x][y];
                        }
                    }
                }
                ret[i][j] = sum / num;
            }
        }
        return ret;
    }

}
