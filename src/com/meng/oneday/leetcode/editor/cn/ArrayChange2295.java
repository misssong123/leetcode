package com.meng.oneday.leetcode.editor.cn;

import java.util.*;

class ArrayChange2295 {
    /**
     * 解答成功:
     * 	执行耗时:45 ms,击败了25.00% 的Java用户
     * 	内存消耗:137.8 MB,击败了75.00% 的Java用户
     * @param nums
     * @param operations
     * @return
     */
    public int[] arrayChange2295(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0 ; i < nums.length ; i++) {
            map.put(nums[i], i);
        }
        for(int[] op : operations){
            map.put(op[1], map.get(op[0]));
            map.remove(op[0]);
        }
        int [] res = new int[nums.length];
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            res[entry.getValue()] = entry.getKey();
        }
        return res;
    }

    /**
     * 解答成功:
     * 	执行耗时:30 ms,击败了91.67% 的Java用户
     * 	内存消耗:135.8 MB,击败了91.67% 的Java用户
     * @param nums
     * @param operations
     * @return
     */
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> mp = new HashMap<>();
        for (int i = operations.length - 1; i >= 0; i--) {
            int x = operations[i][0];
            int y = operations[i][1];
            mp.put(x, mp.getOrDefault(y, y)); // x 直接变为 y 要变成的数
        }

        for (int i = 0; i < nums.length; i++) {
            nums[i] = mp.getOrDefault(nums[i], nums[i]);
        }
        return nums;
    }

}
