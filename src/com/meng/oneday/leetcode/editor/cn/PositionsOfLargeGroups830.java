package com.meng.oneday.leetcode.editor.cn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class LargeGroupPositions830 {
    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了98.73% 的Java用户
     * 	内存消耗:45.2 MB,击败了40.51% 的Java用户
     * @param s
     * @return
     */
    public List<List<Integer>> largeGroupPositions830(String s) {
        int left = 0 ;
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != s.charAt(left)){
                if (i - left >= 3){
                    res.add(List.of(left,i-1));
                }
                left = i;
            }
        }
        if (s.length() - left >= 3){
            res.add(List.of(left,s.length()-1));
        }
        return res;
    }

    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了98.73% 的Java用户
     * 	内存消耗:44.8 MB,击败了98.73% 的Java用户
     * @param s
     * @return
     */
    public List<List<Integer>> largeGroupPositions(String s) {
        List<List<Integer>> ret = new ArrayList<List<Integer>>();
        int n = s.length();
        int num = 1;
        for (int i = 0; i < n; i++) {
            if (i == n - 1 || s.charAt(i) != s.charAt(i + 1)) {
                if (num >= 3) {
                    ret.add(Arrays.asList(i - num + 1, i));
                }
                num = 1;
            } else {
                num++;
            }
        }
        return ret;
    }

}
