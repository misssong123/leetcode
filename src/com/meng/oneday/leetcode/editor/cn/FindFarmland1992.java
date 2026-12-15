package com.meng.oneday.leetcode.editor.cn;

import java.util.ArrayList;
import java.util.List;

class FindFarmland1992 {
    /**
     * 解答成功:
     * 	执行耗时:4 ms,击败了63.16% 的Java用户
     * 	内存消耗:97.9 MB,击败了15.79% 的Java用户
     * @param land
     * @return
     */
    public int[][] findFarmland1992(int[][] land) {
        int m = land.length , n = land[0].length;
        boolean[][] visited = new boolean[m][n];
        List<int[]> list = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1 && !visited[i][j]){
                    int x = i , y = j;
                    while (x < m && land[x][y] == 1){
                        x++;
                    }
                    while (y < n && land[x-1][y] == 1){
                        y++;
                    }
                    for (int k = i; k < x; k++) {
                        for (int l = j; l < y; l++) {
                            visited[k][l] = true;
                        }
                    }
                    list.add(new int[]{i,j,x-1,y-1});
                }
            }
        }
        return list.toArray(new int[0][]);
    }

    /**
     * 解答成功:
     * 	执行耗时:4 ms,击败了63.16% 的Java用户
     * 	内存消耗:89.2 MB,击败了78.95% 的Java用户
     * @param land
     * @return
     */
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> ans = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // 寻找矩形左上角：当前是 1 且左边和上边相邻格子必须都是 0
                if (land[i][j] == 0 || j > 0 && land[i][j - 1] > 0 || i > 0 && land[i - 1][j] > 0) {
                    continue;
                }
                // 寻找矩形右下角
                int r = i;
                while (r + 1 < m && land[r + 1][j] > 0) {
                    r++;
                }
                int c = j;
                while (c + 1 < n && land[i][c + 1] > 0) {
                    c++;
                }
                ans.add(new int[]{i, j, r, c});
            }
        }
        return ans.toArray(int[][]::new);
    }

}
