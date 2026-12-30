package com.meng.oneday.leetcode.editor.cn;

class CanMakeSquare3127 {
    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了33.33% 的Java用户
     * 	内存消耗:43 MB,击败了22.22% 的Java用户
     * @param grid
     * @return
     */
    public boolean canMakeSquare3127(char[][] grid) {
        int[][] points = {{0,0},{0,1},{1,0},{1,1}};
        for (int[] point : points) {
            if (canMakeSquare(point[0],point[1],grid)){
                return true;
            }
        }
        return false;
    }

    private boolean canMakeSquare(int x, int y, char[][] grid) {
        int bCnt = 0 , wCnt = 0;
        for (int j = x; j < x + 2; j++) {
            for (int k = y; k < y + 2; k++) {
                if (grid[j][k] == 'B'){
                    bCnt++;
                }else {
                    wCnt++;
                }
            }
        }
        return bCnt >=3 || wCnt >= 3;
    }

    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了33.33% 的Java用户
     * 	内存消耗:43.1 MB,击败了11.11% 的Java用户
     * @param grid
     * @return
     */
    public boolean canMakeSquare(char[][] grid) {
        return check(grid, 0, 0) || check(grid, 0, 1) || check(grid, 1, 0) || check(grid, 1, 1);
    }

    private boolean check(char[][] grid, int i, int j) {
        int[] cnt = new int[2];
        cnt[grid[i][j] & 1]++;
        cnt[grid[i][j + 1] & 1]++;
        cnt[grid[i + 1][j] & 1]++;
        cnt[grid[i + 1][j + 1] & 1]++;
        return cnt[0] != 2;
    }
}
