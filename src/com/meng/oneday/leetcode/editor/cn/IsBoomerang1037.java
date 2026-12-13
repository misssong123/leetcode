package com.meng.oneday.leetcode.editor.cn;

class IsBoomerang1037 {
    /**
     * 解答成功:
     * 	执行耗时:0 ms,击败了100.00% 的Java用户
     * 	内存消耗:42.4 MB,击败了28.13% 的Java用户
     * @param points
     * @return
     */
    public boolean isBoomerang1037(int[][] points) {
        if (points[0][0] == points[1][0] && points[0][0] == points[2][0]) {
            return false;
        }
        if (points[0][1] == points[1][1] && points[0][1] == points[2][1]) {
            return false;
        }
        if (points[0][0] == points[1][0] && points[0][1] == points[1][1]) {
            return false;
        }
        if (points[0][0] == points[2][0] && points[0][1] == points[2][1]) {
            return false;
        }
        if (points[1][0] == points[2][0] && points[1][1] == points[2][1]) {
            return false;
        }
        double k1 = (points[0][0] == points[1][0]) ? Double.MAX_VALUE : (points[0][1] - points[1][1]) / (double) (points[0][0] - points[1][0]);
        double k2 = (points[0][0] == points[2][0]) ? Double.MAX_VALUE : (points[0][1] - points[2][1]) / (double) (points[0][0] - points[2][0]);
        return k1 != k2;
    }

    /**
     * 解答成功:
     * 	执行耗时:0 ms,击败了100.00% 的Java用户
     * 	内存消耗:42.2 MB,击败了87.50% 的Java用户
     * @param points
     * @return
     */
    public boolean isBoomerang(int[][] points) {
        int[] v1 = {points[1][0] - points[0][0], points[1][1] - points[0][1]};
        int[] v2 = {points[2][0] - points[0][0], points[2][1] - points[0][1]};
        return v1[0] * v2[1] - v1[1] * v2[0] != 0;
    }

}
