package com.meng.oneday.leetcode.editor.cn;

class CanAliceWin3232 {
    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:44.8 MB,击败了34.78% 的Java用户
     * @param nums
     * @return
     */
    public boolean canAliceWin3232(int[] nums) {
        int sum = 0,l = 0;
        for (int num : nums) {
            sum+=num;
            if (num >= 10){
                l+=num;
            }
        }
        return sum != l * 2;
    }

    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:44.6 MB,击败了73.91% 的Java用户
     * @param nums
     * @return
     */
    public boolean canAliceWin(int[] nums) {
        int s = 0;
        for (int x : nums) {
            s += x < 10 ? x : -x;
        }
        return s != 0;
    }
}
