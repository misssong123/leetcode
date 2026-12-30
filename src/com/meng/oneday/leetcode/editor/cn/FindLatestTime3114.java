package com.meng.oneday.leetcode.editor.cn;

class FindLatestTime3114 {
    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:43.3 MB,击败了78.57% 的Java用户
     * @param s
     * @return
     */
    public String findLatestTime3114(String s) {
        char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '?') {
                if (i == 0){
                    if (chars[1] == '?' || chars[1] < '2'){
                        chars[0] = '1';
                    }else {
                        chars[0] = '0';
                    }
                }else if (i == 1){
                    if (chars[0] == '0'){
                        chars[1] = '9';
                    }else {
                        chars[1] = '1';
                    }
                }else if (i == 3){
                    chars[3] = '5';
                }else if (i == 4){
                    chars[4] = '9';
                }
            }
        }
        return new String(chars);
    }

    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:43.2 MB,击败了100.00% 的Java用户
     * @param s
     * @return
     */
    public String findLatestTime(String s) {
        char[] t = s.toCharArray();
        if (t[0] == '?') {
            t[0] = t[1] == '?' || t[1] <= '1' ? '1' : '0';
        }
        if (t[1] == '?') {
            t[1] = t[0] == '1' ? '1' : '9';
        }
        if (t[3] == '?') {
            t[3] = '5';
        }
        if (t[4] == '?') {
            t[4] = '9';
        }
        return new String(t);
    }

}
