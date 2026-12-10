package com.meng.oneday.leetcode.editor.cn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class ShortestToChar821 {
    /**
     * 解答成功:
     * 	执行耗时:4 ms,击败了16.42% 的Java用户
     * 	内存消耗:43.3 MB,击败了55.22% 的Java用户
     * @param s
     * @param c
     * @return
     */
    public int[] shortestToChar821(String s, char c) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c) {
                list.add(i);
            }
        }
        int index = 0;
        int[] res = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            if (index < list.size() ) {
                if (index > 0){
                    res[i] = Math.min(
                            Math.abs(i - list.get(index))
                            ,Math.abs(i - list.get(index - 1)));
                }else {
                    res[i] = Math.abs(i - list.get(index));
                }
                if (list.get(index) == i){
                    index++;
                }
            }else {
                res[i] = Math.abs(i - list.getLast());
            }
        }
        return res;
    }

    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:43.1 MB,击败了91.04% 的Java用户
     * @param s
     * @param c
     * @return
     */
    public int[] shortestToChar(String s, char c) {
        int n = s.length();
        int[] ans = new int[n];
        Arrays.fill(ans, n + 1);
        for (int i = 0, j = -1; i < n; i++) {
            if (s.charAt(i) == c) j = i;
            if (j != -1) ans[i] = i - j;
        }
        for (int i = n - 1, j = -1; i >= 0; i--) {
            if (s.charAt(i) == c) j = i;
            if (j != -1) ans[i] = Math.min(ans[i], j - i);
        }
        return ans;
    }

}
