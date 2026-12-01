package com.meng.oneday.leetcode.editor.cn;

import java.util.Arrays;
import java.util.Comparator;

class CountIntersectingIntervals4056 {
    /**
     * 解答成功:
     * 	执行耗时:9 ms,击败了18.67% 的Java用户
     * 	内存消耗:46.2 MB,击败了41.67% 的Java用户
     * @param intervals
     * @return
     */
    public int countIntersectingIntervals4056(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[1]));
        int res = 0;
        for (int i = 1 ; i < intervals.length ; i++){
            for (int j = i-1 ; j >= 0 ; j--){
                if (intervals[i][0] <= intervals[j][1]){
                    res++;
                }else {
                    break;
                }
            }
        }
        return res;
    }

    /**
     * 解答成功:
     * 	执行耗时:7 ms,击败了51.33% 的Java用户
     * 	内存消耗:46.5 MB,击败了6.67% 的Java用户
     * @param intervals
     * @return
     */
    public int countIntersectingIntervals(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        long ans = (long) n * (n - 1) / 2;
        // 对于每个左端点 start，右端点 < start 的区间都与之不相交
        int j = 0;
        for (int start : starts) {
            while (j < n && ends[j] < start) {
                j++;
            }
            // [0, j-1] 的区间与当前区间不相交，这有 j 个
            ans -= j;
        }
        return (int)ans;
    }

}
