package com.meng.oneday.leetcode.editor.cn;

class SumOfGoodNumbers3452 {
    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:44.7 MB,击败了45.00% 的Java用户
     * @param nums
     * @param k
     * @return
     */
    public int sumOfGoodNumbers3452(int[] nums, int k) {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i >= k && nums[i] <= nums[i-k]){
                continue;
            }
            if (i + k < nums.length && nums[i] <= nums[i+k]){
                continue;
            }
            sum += nums[i];
        }
        return sum;
    }
}
