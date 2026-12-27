package com.meng.oneday.leetcode.editor.cn;

class ScoreBalance3707 {
    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:43.1 MB,击败了46.15% 的Java用户
     * @param s
     * @return
     */
    public boolean scoreBalance3707(String s) {
        int l = 0 , r = s.length()-1;
        int lSum = s.charAt(l) - 'a' + 1 , rSum = s.charAt(r) - 'a' + 1;
        while (l < r){
            if (l == r - 1){
                break;
            }
            if (lSum <= rSum){
                lSum += s.charAt(++l) - 'a' + 1;
            }else {
                rSum += s.charAt(--r) - 'a' + 1;
            }
        }

        return lSum == rSum;
    }

    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:43.1 MB,击败了53.85% 的Java用户
     * @param S
     * @return
     */
    public boolean scoreBalance(String S) {
        char[] s = S.toCharArray();
        int total = 0;
        for (char b : s) {
            total += b & 31;
        }

        int left = 0;
        for (char b : s) { // 字母位置是正数，可以遍历到 s 末尾（末尾一定不满足要求）
            left += b & 31;
            if (left * 2 == total) {
                return true;
            }
        }
        return false;
    }

}
