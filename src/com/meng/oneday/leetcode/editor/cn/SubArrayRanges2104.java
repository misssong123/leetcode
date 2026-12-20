package com.meng.oneday.leetcode.editor.cn;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class SubArrayRanges2104 {
    /**
     * 解答成功:
     * 	执行耗时:19 ms,击败了13.73% 的Java用户
     * 	内存消耗:45.5 MB,击败了84.31% 的Java用户
     * @param nums
     * @return
     */
    public long subArrayRanges2104(int[] nums) {
        long res = 0;
        for (int i = 0; i < nums.length; i++) {
            int min = nums[i], max = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                res += max - min;
            }
        }
        return res;
    }


    /**
     * 解答成功:
     * 	执行耗时:11 ms,击败了86.27% 的Java用户
     * 	内存消耗:45.5 MB,击败了86.27% 的Java用户
     * @param nums
     * @return
     */
    public long subArrayRanges(int[] nums) {
        long ans = solve(nums);
        for (int i = 0; i < nums.length; i++) { // 小技巧：所有元素取反后，算的就是最小值的贡献
            nums[i] *= -1;
        }
        return ans + solve(nums);
    }
    private long solve(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(right, n);
        Deque<Integer> st = new ArrayDeque<>(); // 更快的写法见【Java 数组】
        st.push(-1); // 哨兵
        for (int i = 0; i < n; i++) {
            while (st.size() > 1 && nums[st.peek()] <= nums[i]) {
                right[st.pop()] = i;
            }
            left[i] = st.peek();
            st.push(i);
        }

        long ans = 0;
        for (int i = 0; i < n; i++) {
            ans += (long) (i - left[i]) * (right[i] - i) * nums[i];
        }
        return ans;
    }

}
