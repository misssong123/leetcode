package com.meng.oneday.leetcode.editor.cn;

class FirstMatchingIndex3884 {
    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:42.7 MB,击败了60.00% 的Java用户
     * @param s
     * @return
     */
    public int firstMatchingIndex(String s) {
        char[] chars = s.toCharArray();
        for (int i = 0 , j = s.length() - 1 ; i <= j ; i++,j--) {
            if (chars[i] == chars[j]){
                return i;
            }
        }
        return -1;
    }
}
