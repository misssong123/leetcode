package com.meng.oneday.leetcode.editor.cn;

import java.util.Arrays;

class MinMovesToSeat2037 {
    /**
     * 解答成功:
     * 	执行耗时:5 ms,击败了97.44% 的Java用户
     * 	内存消耗:45.8 MB,击败了82.05% 的Java用户
     * @param seats
     * @param students
     * @return
     */
    public int minMovesToSeat2037(int[] seats, int[] students) {
        int step = 0;
        Arrays.sort(seats);
        Arrays.sort(students);
        for (int i = 0; i < seats.length; i++) {
            step += Math.abs(seats[i] - students[i]);
        }
        return step;
    }

}
