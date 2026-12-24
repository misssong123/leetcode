package com.meng.oneday.leetcode.editor.cn;

class MaximizeExpressionOfThree3745 {
    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:44.3 MB,击败了81.25% 的Java用户
     * @param nums
     * @return
     */
    public int maximizeExpressionOfThree3745(int[] nums) {
        int min = Integer.MAX_VALUE,
                max1 = Integer.MIN_VALUE,max2 = Integer.MIN_VALUE;
        for (int num : nums) {
            min = Math.min(min,num);
            if (num > max1){
                max2 = max1;
                max1 = num;
            }else if (num > max2){
                max2 = num;
            }
        }
        return max1 + max2 - min;
    }
}
