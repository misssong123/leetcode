package com.meng.oneday.leetcode.editor.cn;

import java.util.HashMap;
import java.util.Map;

class KthDistinct2053 {
    /**
     * 解答成功:
     * 	执行耗时:7 ms,击败了81.25% 的Java用户
     * 	内存消耗:45.3 MB,击败了100.00% 的Java用户
     * @param arr
     * @param k
     * @return
     */
    public String kthDistinct2053(String[] arr, int k) {
        Map<String,Integer> map = new HashMap<>();
        for (String s : arr) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        int cnt = 0;
        for (String s : arr) {
            if (map.get(s) > 1){
                continue;
            }
            cnt ++;
            if (cnt == k){
                return s;
            }
        }
        return "";
    }

    /**
     * 解答成功:
     * 	执行耗时:7 ms,击败了81.25% 的Java用户
     * 	内存消耗:45.9 MB,击败了6.25% 的Java用户
     * @param arr
     * @param k
     * @return
     */
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> cnt = new HashMap<>();
        for (String s : arr) {
            cnt.merge(s, 1, Integer::sum); // cnt[s]++
        }

        for (String s : arr) {
            if (cnt.get(s) == 1 && --k == 0) {
                return s;
            }
        }

        return "";
    }
}
