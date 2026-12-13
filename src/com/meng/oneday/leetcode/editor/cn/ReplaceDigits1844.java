package com.meng.oneday.leetcode.editor.cn;

class ReplaceDigits1844 {
    /**
     * 解答成功:
     * 	执行耗时:0 ms,击败了100.00% 的Java用户
     * 	内存消耗:42.4 MB,击败了41.38% 的Java用户
     * @param s
     * @return
     */
    public String replaceDigits1844(String s) {
        char[] chars = s.toCharArray();
        for (int i = 0 ; i < chars.length ; i += 2){
            if (i + 1 >= chars.length){
                break;
            }
            chars[i+1] = (char)('a' + (chars[i] - 'a') + (chars[i+1] - '0'));
        }
        return new String(chars);
    }

    /**
     * 解答成功:
     * 	执行耗时:0 ms,击败了100.00% 的Java用户
     * 	内存消耗:42.2 MB,击败了75.86% 的Java用户
     * @param s
     * @return
     */
    public String replaceDigits(String s) {
        char[] t = s.toCharArray();
        for (int i = 1; i < t.length; i += 2) {
            t[i] += t[i - 1] - '0'; // t[i] = t[i-1] + (t[i] - '0')
        }
        return new String(t);
    }

}
