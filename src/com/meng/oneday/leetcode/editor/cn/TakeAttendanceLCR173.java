package com.meng.oneday.leetcode.editor.cn;

class TakeAttendanceLCR173 {
    /**
     * 解答成功:
     * 	执行耗时:0 ms,击败了100.00% 的Java用户
     * 	内存消耗:46.7 MB,击败了13.33% 的Java用户
     * @param records
     * @return
     */
    public int takeAttendanceLCR173(int[] records) {
        int n = records.length;
        for (int i = 0; i < n; i++) {
            if (records[i] == i) {
                continue;
            }
            return records[i]-1;
        }
        return n;
    }

    /**
     * 解答成功:
     * 	执行耗时:0 ms,击败了100.00% 的Java用户
     * 	内存消耗:46.6 MB,击败了40.00% 的Java用户
     * @param nums
     * @return
     */
    public int takeAttendance(int[] nums) {
        int l = 0, r = nums.length - 1;
        while (l < r) {
            int mid = l + r + 1 >> 1;
            if (nums[mid] == mid) l = mid;
            else r = mid - 1;
        }
        return nums[r] != r ? r : r + 1;
    }

}
