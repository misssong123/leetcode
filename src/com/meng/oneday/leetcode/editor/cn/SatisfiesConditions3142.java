package com.meng.oneday.leetcode.editor.cn;

class SatisfiesConditions3142 {
    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:45.5 MB,击败了100.00% 的Java用户
     * @param grid
     * @return
     */
    public boolean satisfiesConditions3142(int[][] grid) {
        int n = grid.length,m = grid[0].length;
        //检查每列是否都相等
        for (int i = 0; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (grid[j][i] != grid[j-1][i]){
                    return false;
                }
            }
        }
        //检查首行是否都不相等
        for (int i = 1 ; i < m ; i++){
            if (grid[0][i] == grid[0][i-1]){
                return false;
            }
        }
        return true;
    }
}
