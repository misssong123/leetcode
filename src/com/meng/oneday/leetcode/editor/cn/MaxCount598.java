package com.meng.oneday.leetcode.editor.cn;

class MaxCount598 {
    /**
     * 解答成功:
     * 	执行耗时:0 ms,击败了100.00% 的Java用户
     * 	内存消耗:48 MB,击败了14.54% 的Java用户
     * @param m
     * @param n
     * @param ops
     * @return
     */
    public int maxCount598(int m, int n, int[][] ops) {
        int minRow = m, minCol = n;
        for (int[] op : ops) {
            minRow = Math.min(minRow, op[0]);
            minCol = Math.min(minCol, op[1]);
        }
        return minRow * minCol;
    }
}
