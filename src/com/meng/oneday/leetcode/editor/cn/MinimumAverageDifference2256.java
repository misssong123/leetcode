package com.meng.oneday.leetcode.editor.cn;

class MinimumAverageDifference2256 {
    /**
     * 解答成功:
     * 	执行耗时:3 ms,击败了100.00% 的Java用户
     * 	内存消耗:90.8 MB,击败了68.75% 的Java用户
     * @param nums
     * @return
     */
    public int minimumAverageDifference2256(int[] nums) {
        int len = nums.length;
        long sum = 0,pre=0;
        int res = len;
        long avg = Integer.MAX_VALUE;
        for (int num : nums){
            sum += num;
        }
        for (int i = 0; i < len; i++) {
            pre += nums[i];
            sum -= nums[i];
            long temp = Math.abs(pre / (i + 1) - (i == len -1 ? 0 :sum /(len - i - 1)));
            if (temp < avg){
                avg = temp;
                res = i;
            }
            if (avg == 0){
                return res;
            }
        }
        return res;
    }

    /**
     * 解答成功:
     * 	执行耗时:6 ms,击败了75.00% 的Java用户
     * 	内存消耗:91.1 MB,击败了18.75% 的Java用户
     * @param nums
     * @return
     */
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int x : nums) {
            total += x;
        }

        long s = 0;
        long minDiff = Long.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < n - 1; i++) {
            s += nums[i];
            long diff = Math.abs(s / (i + 1) - (total - s) / (n - 1 - i));
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        // 特殊处理 i = n-1 的情况
        long diff = total / n;
        if (diff < minDiff) {
            ans = n - 1;
        }

        return ans;
    }
}
