package com.meng.oneday.leetcode.editor.cn;

class MergeTriplets1899 {
    /**
     * 解答成功:
     * 	执行耗时:7 ms,击败了9.09% 的Java用户
     * 	内存消耗:165.1 MB,击败了63.64% 的Java用户
     * @param triplets
     * @param target
     * @return
     */
    public boolean mergeTriplets1899(int[][] triplets, int[] target) {
        int[] res = new int[3];
        for (int[] triplet : triplets) {
            if(triplet[0] <= target[0]
                    && triplet[1] <= target[1]
                    && triplet[2] <= target[2]){
                res[0] = Math.max(res[0], triplet[0]);
                res[1] = Math.max(res[1], triplet[1]);
                res[2] = Math.max(res[2], triplet[2]);
            }
        }
        return res[0] == target[0] && res[1] == target[1] && res[2] == target[2];
    }

    /**
     * 解答成功:
     * 	执行耗时:5 ms,击败了72.73% 的Java用户
     * 	内存消耗:165 MB,击败了77.27% 的Java用户
     * @param a
     * @param t
     * @return
     */
    public boolean mergeTriplets(int[][] a, int[] t) {
        boolean[] found = new boolean[3];
        for (int[] p : a) {
            if (p[0] <= t[0] && p[1] <= t[1] && p[2] <= t[2]) {
                found[0] = found[0] || p[0] == t[0];
                found[1] = found[1] || p[1] == t[1];
                found[2] = found[2] || p[2] == t[2];
            }
        }
        return found[0] && found[1] && found[2];
    }
}
