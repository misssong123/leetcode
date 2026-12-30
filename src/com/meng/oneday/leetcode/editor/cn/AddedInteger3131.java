package com.meng.oneday.leetcode.editor.cn;

class AddedInteger3131 {
    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:44.3 MB,击败了46.67% 的Java用户
     * @param nums1
     * @param nums2
     * @return
     */
    public int addedInteger3131(int[] nums1, int[] nums2) {
        int len1 = nums1.length;
        int min1 = nums1[0],min2 = nums2[0];
        for (int i = 1; i < len1; i++) {
            min1 = Math.min(min1,nums1[i]);
            min2 = Math.min(min2,nums2[i]);
        }
        return min2 - min1;
    }
}
