package com.meng.oneday.leetcode.editor.cn;

import java.util.Arrays;

class HeightChecker1051 {
    /**
     * 解答成功:
     * 	执行耗时:4 ms,击败了68.29% 的Java用户
     * 	内存消耗:42.9 MB,击败了29.27% 的Java用户
     * @param heights
     * @return
     */
    public int heightChecker1051(int[] heights) {
        int[] temp = new int[heights.length];
        System.arraycopy(heights, 0, temp, 0, heights.length);
        Arrays.sort(temp);
        int count = 0;
        for (int i = 0; i < heights.length; i++) {
            if (heights[i] != temp[i]) {
                count++;
            }
        }
        return count;
    }

    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了85.37% 的Java用户
     * 	内存消耗:42.2 MB,击败了100.00% 的Java用户
     * @param heights
     * @return
     */
    public int heightChecker(int[] heights) {
        int[] arr = new int[101];
        for (int height : heights) {
            arr[height]++;
        }
        int count = 0;
        for (int i = 1, j = 0; i < arr.length; i++) {
            while (arr[i]-- > 0) {
                if (heights[j++] != i) count++;
            }
        }
        return count;
    }
}
