package com.meng.oneday.leetcode.editor.cn;

import java.util.ArrayList;
import java.util.List;

class SelfDividingNumbers728 {
    /**
     * 解答成功:
     * 	执行耗时:2 ms,击败了74.04% 的Java用户
     * 	内存消耗:41.9 MB,击败了69.23% 的Java用户
     * @param left
     * @param right
     * @return
     */
    public List<Integer> selfDividingNumbers728(int left, int right) {
        List<Integer> res = new ArrayList<>();
        for (int i = left; i <= right; i++) {
            if (isSelfDividing(i)) {
                res.add(i);
            }
        }
        return res;
    }

    private boolean isSelfDividing(int num) {
        int temp = num;
        while (temp > 0) {
            int digit = temp % 10;
            if (digit == 0 || num % digit != 0) {
                return false;
            }
            temp /= 10;
        }
        return true;
    }
}
