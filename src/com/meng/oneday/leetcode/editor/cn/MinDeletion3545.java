package com.meng.oneday.leetcode.editor.cn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class MinDeletion3545 {
    /**
     * 解答成功:
     * 	执行耗时:3 ms,击败了87.69% 的Java用户
     * 	内存消耗:43.1 MB,击败了90.77% 的Java用户
     * @param s
     * @param k
     * @return
     */
    public int minDeletion3545(String s, int k) {
        int[] cnts = new int[26];
        for (char c : s.toCharArray()){
            cnts[c-'a']++;
        }
        List<Integer> list = new ArrayList<>();
        for (int cnt : cnts){
            if (cnt>0){
                list.add(cnt);
            }
        }
        list.sort(Integer::compareTo);
        int res = 0;
        for (int i = 0 ; i < list.size()-k ; i++){
            res += list.get(i);
        }
        return res;
    }

    /**
     * 解答成功:
     * 	执行耗时:3 ms,击败了87.69% 的Java用户
     * 	内存消耗:43.5 MB,击败了26.15% 的Java用户
     * @param s
     * @param k
     * @return
     */
    public int minDeletion(String s, int k) {
        int[] cnt = new int[26];
        for (char b : s.toCharArray()) {
            cnt[b - 'a']++;
        }

        Arrays.sort(cnt);
        int ans = 0;
        for (int i = 0; i < 26 - k; i++) {
            ans += cnt[i];
        }
        return ans;
    }

}
