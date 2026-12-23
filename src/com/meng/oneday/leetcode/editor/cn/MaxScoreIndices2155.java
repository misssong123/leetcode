package com.meng.oneday.leetcode.editor.cn;

import java.util.ArrayList;
import java.util.List;

class MaxScoreIndices2155 {
    /**
     * 解答成功:
     * 	执行耗时:27 ms,击败了6.67% 的Java用户
     * 	内存消耗:267.7 MB,击败了6.67% 的Java用户
     * @param nums
     * @return
     */
    public List<Integer> maxScoreIndices2155(int[] nums) {
        int n = nums.length;
        //后缀和
        int[] suf = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            suf[i] = nums[i] == 1 ? 1 : 0;
            if(i < n - 1) {
                suf[i] += suf[i + 1];
            }
        }
        List<Integer> res = new ArrayList<>();
        int max = suf[0];
        res.add(0);
        //前缀
        int pre = 0;
        for (int i = 0 ; i < n ; i++){
            pre += nums[i] == 0 ? 1 : 0;
            int sum = pre + (i < n - 1 ? suf[i + 1] : 0);
            if (sum == max) {
                res.add(i + 1);
            }else if (sum > max) {
                max = sum;
                res.clear();
                res.add(i + 1);
            }
        }
        return res;
    }

    /**
     * 解答成功:
     * 	执行耗时:15 ms,击败了100.00% 的Java用户
     * 	内存消耗:247.2 MB,击败了80.00% 的Java用户
     * @param nums
     * @return
     */
    public List<Integer> maxScoreIndices(int[] nums) {
        int left = 0, right = 0;
        for (int v : nums) {
            right += v; // 先算出整个数组的 1 的个数
        }

        int maxSum = right;
        List<Integer> ans = new ArrayList<>();
        ans.add(0);

        for (int i = 0; i < nums.length; i++) {
            int v = nums[i];
            left += v ^ 1; // 不断增加左边 0 的个数
            right -= v;    // 减少右边 1 的个数
            int sum = left + right;
            if (sum > maxSum) { // 更新答案
                maxSum = sum;
                ans.clear();
                ans.add(i + 1);
            } else if (sum == maxSum) {
                ans.add(i + 1);
            }
        }
        return ans;
    }
}
