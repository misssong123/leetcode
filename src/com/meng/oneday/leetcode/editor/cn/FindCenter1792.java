package com.meng.oneday.leetcode.editor.cn;

class FindCenter1792 {
    /**
     * 解答成功:
     * 	执行耗时:0 ms,击败了100.00% 的Java用户
     * 	内存消耗:106 MB,击败了100.00% 的Java用户
     * @param edges
     * @return
     */
    public int findCenter1792(int[][] edges) {
        int[] cnts = new int[edges.length + 2];
        for (int[] edge : edges) {
            cnts[edge[0]]++;
            cnts[edge[1]]++;
            if (cnts[edge[0]] > 1){
                return edge[0];
            }
            if (cnts[edge[1]]  > 1){
                return edge[1];
            }
        }
        return -1;
    }

    /**
     * 解答成功:
     * 	执行耗时:2 ms,击败了44.74% 的Java用户
     * 	内存消耗:106.1 MB,击败了100.00% 的Java用户
     * @param edges
     * @return
     */
    public int findCenterOfficial(int[][] edges) {
        int n = edges.length + 1;
        int[] degrees = new int[n + 1];
        for (int[] edge : edges) {
            degrees[edge[0]]++;
            degrees[edge[1]]++;
        }
        for (int i = 1; ; i++) {
            if (degrees[i] == n - 1) {
                return i;
            }
        }
    }

}
