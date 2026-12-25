package com.meng.oneday.leetcode.editor.cn;

import java.util.Map;

class MinNumberOfFrogs1419 {
    /**
     * 解答成功:
     * 	执行耗时:17 ms,击败了19.75% 的Java用户
     * 	内存消耗:45.4 MB,击败了96.30% 的Java用户
     * @param croakOfFrogs
     * @return
     */
    public int minNumberOfFrogs1419(String croakOfFrogs) {
        if (croakOfFrogs.length() % 5 != 0) {
            return -1;
        }
        Map<Character, Integer> map = Map.of('c', 1, 'r', 2, 'o', 3, 'a', 4, 'k', 5);
        int[] count = new int[6];
        for(char c : croakOfFrogs.toCharArray()){
            int index = map.get(c);
            if (count[index - 1] <= 0) {
                if (index == 1){
                    count[index]++;
                    continue;
                }
                return -1;
            }
            count[index - 1]--;
            count[index%5]++;
        }
        for (int i = 1; i < 5; i++) {
            if (count[i] != 0){
                return -1;
            }
        }
        return count[0];
    }
    // 数组比哈希表快。's' 保证 "croak" 中的任意字符都不会越界
    private static final char[] PREVIOUS = new char['s'];

    static { // 预处理每个字母在 "croak" 中的上一个字母
        char[] s = "croakc".toCharArray();
        for (int i = 1; i < s.length; i++) {
            PREVIOUS[s[i]] = s[i - 1];
        }
    }

    /**
     * 解答成功:
     * 	执行耗时:5 ms,击败了98.77% 的Java用户
     * 	内存消耗:45.6 MB,击败了71.60% 的Java用户
     * @param croakOfFrogs
     * @return
     */
    public int minNumberOfFrogs(String croakOfFrogs) {
        int[] cnt = new int['s'];
        for (char ch : croakOfFrogs.toCharArray()) {
            char pre = PREVIOUS[ch]; // pre 为 ch 在 "croak" 中的上一个字母
            if (cnt[pre] > 0) { // 如果有青蛙发出了 pre 的声音
                cnt[pre]--; // 复用一只
            } else if (ch != 'c') { // 否则青蛙必须从 'c' 开始蛙鸣
                return -1; // 不符合要求
            }
            cnt[ch]++; // 发出了 ch 的声音
        }
        if (cnt['c'] > 0 || cnt['r'] > 0 || cnt['o'] > 0 || cnt['a'] > 0) {
            return -1; // 有发出其它声音的青蛙，不符合要求
        }
        return cnt['k']; // 最后青蛙们都发出了 'k' 的声音
    }

}
