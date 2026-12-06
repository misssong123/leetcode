package com.meng.oneday.leetcode.editor.cn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class FindDisappearedNumbers4031 {
    /**
     * 解答成功:
     * 	执行耗时:58 ms,击败了63.64% 的Java用户
     * 	内存消耗:163.1 MB,击败了52.73% 的Java用户
     * @param nums
     * @param lower
     * @param upper
     * @return
     */
    public List<List<Integer>> findDisappearedNumbers4031(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        List<List<Integer>> list = new ArrayList<>();
        int len = nums.length;
        if (nums[0] > lower) {
            list.add(Arrays.asList(lower, Math.min(nums[0] - 1,upper)));
        }
        for (int i = 1; i < len; i++) {
            if (nums[i] - nums[i - 1] > 1) {
                if (nums[i-1] >= upper){
                    break;
                }
                if (nums[i] <= lower) {
                    continue;
                }
                list.add(Arrays.asList(Math.max(lower, nums[i - 1] + 1),
                        Math.min(upper, nums[i] - 1)));
            }
        }
        if (nums[len-1] < upper) {
            list.add(Arrays.asList(Math.max(lower, nums[len - 1] + 1), upper));
        }
        return list;
    }

    /**
     * 解答成功:
     * 	执行耗时:59 ms,击败了54.55% 的Java用户
     * 	内存消耗:159.6 MB,击败了90.91% 的Java用户
     * @param nums
     * @param lower
     * @param upper
     * @return
     */
    public List<List<Integer>> findDisappearedNumbers(int[] nums,
                                                      int lower, int upper) {
        int[] a = Arrays.copyOf(nums, nums.length + 2);
        a[nums.length] = lower - 1;
        a[nums.length + 1] = upper + 1;
        Arrays.sort(a);

        int l = Arrays.binarySearch(a, lower);
        if (l < 0) l = ~l; // 见 Arrays.binarySearch 源码
        int r = Arrays.binarySearch(a, upper);
        if (r < 0) r = ~r;

        List<List<Integer>> ans = new ArrayList<>();
        for (int i = l; i <= r; i++) {
            if (a[i] - a[i - 1] > 1) {
                ans.add(List.of(a[i - 1] + 1, a[i] - 1));
            }
        }
        return ans;
    }
}
