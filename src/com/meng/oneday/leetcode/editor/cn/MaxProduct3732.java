package com.meng.oneday.leetcode.editor.cn;

import java.util.Arrays;

class MaxProduct3732 {
    /**
     * 解答成功:
     * 	执行耗时:47 ms,击败了21.05% 的Java用户
     * 	内存消耗:95.4 MB,击败了36.84% 的Java用户
     * @param nums
     * @return
     */
    public long maxProduct3732(int[] nums) {
        long max = 100000,min = -100000;
        Arrays.sort(nums);
        int len = nums.length ;
        return Math.max(
                Math.max(max*nums[0] * nums[1],
                        max*nums[len-1]* nums[len-2])
                ,min *nums[0]*  nums[len-1]);
    }

    /**
     * 解答成功:
     * 	执行耗时:5 ms,击败了100.00% 的Java用户
     * 	内存消耗:95.6 MB,击败了15.79% 的Java用户
     * @param nums
     * @return
     */
    public long maxProductOther(int[] nums) {
        int mx = 0;
        int mx2 = 0;
        for (int x : nums) {
            x = Math.abs(x);
            if (x > mx) {
                mx2 = mx; // 原来的最大变成次大
                mx = x; // x 是新的最大
            } else if (x > mx2) {
                mx2 = x; // 最大不变，x 是新的次大
            }
        }
        return 100000L * mx * mx2;
    }

}
