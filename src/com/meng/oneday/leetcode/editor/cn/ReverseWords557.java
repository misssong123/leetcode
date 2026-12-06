package com.meng.oneday.leetcode.editor.cn;

class ReverseWords557 {
    /**
     * 解答成功:
     * 	执行耗时:7 ms,击败了27.92% 的Java用户
     * 	内存消耗:46.1 MB,击败了31.67% 的Java用户
     * @param s
     * @return
     */
    public String reverseWords557(String s) {
        StringBuilder sb = new StringBuilder();
        int l = 0 , r = 0;
        while (r < s.length()){
            while (r < s.length()
                    && s.charAt(r) != ' '){
                r++;
            }
            for (int i = r - 1; i >= l; i--) {
                sb.append(s.charAt(i));
            }
            if (r < s.length()){
                sb.append(' ');
            }
            r++;
            l = r;
        }
        return sb.toString();
    }

    /**
     * 解答成功:
     * 	执行耗时:14 ms,击败了8.33% 的Java用户
     * 	内存消耗:46 MB,击败了45.00% 的Java用户
     * @param s
     * @return
     */
    public String reverseWords(String s) {
        StringBuffer ret = new StringBuffer();
        int length = s.length();
        int i = 0;
        while (i < length) {
            int start = i;
            while (i < length && s.charAt(i) != ' ') {
                i++;
            }
            for (int p = start; p < i; p++) {
                ret.append(s.charAt(start + i - 1 - p));
            }
            while (i < length && s.charAt(i) == ' ') {
                i++;
                ret.append(' ');
            }
        }
        return ret.toString();
    }

}
