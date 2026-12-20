package com.meng.oneday.leetcode.editor.cn;

import java.util.Arrays;

class SmallestRangeII910 {
    /**
     * 让小的变大，大的变小
     * 解答成功:
     * 	执行耗时:14 ms,击败了90.32% 的Java用户
     * 	内存消耗:46.63 MB,击败了41.94% 的Java用户
     * @param nums
     * @param k
     * @return
     */
    public int smallestRangeII(int[] nums, int k) {
        Arrays.sort(nums);
        int len = nums.length,res = nums[len - 1] - nums[0];
        //将前i个变大，后面的变小
        for (int i = 1 ; i < len ; i++){
            int min = Math.min(nums[0] + k,nums[i] - k);
            int max = Math.max(nums[i-1] + k ,nums[len-1] - k);
            res = Math.min(res,max - min);
        }
        return res;
    }
    /**
     * 思路错误
     * @param nums
     * @param k
     * @return
     */
    public int smallestRangeII910(int[] nums, int k) {
        int len = nums.length;
        Arrays.sort(nums);
        if (nums[0] == nums[len - 1]) {
            return 0;
        }
        if (k >= nums[len - 1] - nums[0] || k >= nums[nums.length - 1]) {
            return nums[len - 1] - nums[0];
        }
        int mid = Math.max((nums[0] + nums[len-1])/2,k);
        for (int i = 0; i < len; i++) {
            if (nums[i] <= mid) {
                nums[i] += k;
            }else {
                nums[i] -= k;
            }
        }
        Arrays.sort(nums);
        return nums[len-1] - nums[0];
    }

    /**
     * > 2026/12/18 10:44:34
     * 解答成功:
     * 	执行耗时:14 ms,击败了90.32% 的Java用户
     * 	内存消耗:46.3 MB,击败了93.55% 的Java用户
     * @param nums
     * @param k
     * @return
     */
    public int smallestRangeIIOther(int[] nums, int k) {
        Arrays.sort(nums);
        int n = nums.length;
        int ans = nums[n - 1] - nums[0];
        for (int i = 1; i < n; i++) {
            int mx = Math.max(nums[i - 1] + k, nums[n - 1] - k);
            int mn = Math.min(nums[0] + k, nums[i] - k);
            ans = Math.min(ans, mx - mn);
        }
        return ans;
    }
}
