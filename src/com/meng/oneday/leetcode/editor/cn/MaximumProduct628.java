package com.meng.oneday.leetcode.editor.cn;

import java.util.Arrays;

class MaximumProduct628 {
    /**
     * 解答成功:
     * 	执行耗时:17 ms,击败了13.17% 的Java用户
     * 	内存消耗:47.6 MB,击败了12.20% 的Java用户
     * @param nums
     * @return
     */
    public int maximumProduct628(int[] nums) {
        Arrays.sort(nums);
        int index = -1;
        int len = nums.length;
        //首个大于1的下标
        for (int i = 0; i < len; i++) {
            if (nums[i] > 0) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            return nums[nums.length - 1] * nums[nums.length - 2] * nums[nums.length - 3];
        }
        //正数数量小于3个
        if (len - index < 3){
            return nums[0] * nums[1] * nums[len - 1];
        }
        return Math.max(nums[0] * nums[1] * nums[len - 1], nums[len - 1] * nums[len - 2] * nums[len - 3]);
    }

    /**
     * 解答成功:
     * 	执行耗时:17 ms,击败了13.17% 的Java用户
     * 	内存消耗:47.4 MB,击败了47.32% 的Java用户
     * @param nums
     * @return
     */
    public int maximumProductOther(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        return Math.max(nums[n - 3] * nums[n - 2] * nums[n - 1], nums[0] * nums[1] * nums[n - 1]);
    }

    /**
     * 解答成功:
     * 	执行耗时:2 ms,击败了99.02% 的Java用户
     * 	内存消耗:46.5 MB,击败了91.71% 的Java用户
     * @param nums
     * @return
     */
    public int maximumProduct(int[] nums) {
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int max3 = Integer.MIN_VALUE;

        for (int x : nums) {
            // 维护最小值和次小值
            if (x < min1) {
                min2 = min1;
                min1 = x;
            } else if (x < min2) {
                min2 = x;
            }

            // 维护前三大
            if (x > max1) {
                max3 = max2;
                max2 = max1;
                max1 = x;
            } else if (x > max2) {
                max3 = max2;
                max2 = x;
            } else if (x > max3) {
                max3 = x;
            }
        }

        return Math.max(max1 * max2 * max3, min1 * min2 * max1);
    }


}
