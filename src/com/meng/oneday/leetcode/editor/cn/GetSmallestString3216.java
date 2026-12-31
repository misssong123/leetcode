package com.meng.oneday.leetcode.editor.cn;

class GetSmallestString3216 {
    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:43.4 MB,击败了87.50% 的Java用户
     * @param s
     * @return
     */
    public String getSmallestString3216(String s) {
        char[] chars = s.toCharArray();
        for (int i = 1; i < chars.length; i++) {
            int pre = chars[i - 1] - '0';
            int cur = chars[i] - '0';
            if (pre > cur && (pre - cur) % 2 == 0) {
                char temp = chars[i];
                chars[i] = chars[i - 1];
                chars[i - 1] = temp;
                break;
            }
        }
        return new String(chars);
    }

    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:43.8 MB,击败了31.25% 的Java用户
     * @param s
     * @return
     */
    public String getSmallestString(String s) {
        char[] t = s.toCharArray();
        for (int i = 1; i < t.length; i++) {
            char x = t[i - 1];
            char y = t[i];
            if (x > y && x % 2 == y % 2) {
                t[i - 1] = y;
                t[i] = x;
                break;
            }
        }
        return new String(t);
    }

}
