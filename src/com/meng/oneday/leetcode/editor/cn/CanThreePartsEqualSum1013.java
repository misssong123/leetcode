package com.meng.oneday.leetcode.editor.cn;

class CanThreePartsEqualSum1013 {
    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:54.8 MB,击败了10.94% 的Java用户
     * @param arr
     * @return
     */
    public boolean canThreePartsEqualSum1013(int[] arr) {
        long sum = 0;
        for (int i : arr) {
            sum += i;
        }
        if (sum % 3 != 0) {
            return false;
        }
        long target = sum / 3;
        long curSum = 0;
        int count = 0;
        for (int j : arr) {
            curSum += j;
            if (curSum == target) {
                count++;
                curSum = 0;
            }
            if (count == 3) {
                return true;
            }
        }
        return false;
    }

    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:54.7 MB,击败了25.00% 的Java用户
     * @param A
     * @return
     */
    public boolean canThreePartsEqualSum(int[] A) {
        int s = 0;
        for (int num : A) {
            s += num;
        }
        if (s % 3 != 0) {
            return false;
        }
        int target = s / 3;
        int n = A.length, i = 0, cur = 0;
        while (i < n) {
            cur += A[i];
            if (cur == target) {
                break;
            }
            ++i;
        }
        if (cur != target) {
            return false;
        }
        int j = i + 1;
        while (j + 1 < n) {  // 需要满足最后一个数组非空
            cur += A[j];
            if (cur == target * 2) {
                return true;
            }
            ++j;
        }
        return false;
    }

}
