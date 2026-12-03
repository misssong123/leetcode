package com.meng.oneday.leetcode.editor.cn;

class MinFlips1529 {
    /**
     * 解答成功:
     * 	执行耗时:8 ms,击败了10.71% 的Java用户
     * 	内存消耗:45.4 MB,击败了85.71% 的Java用户
     * @param target
     * @return
     */
    public int minFlips1529(String target) {
       //查找第一个1的位置
        int first = target.indexOf('1');
        if (first == -1) {
            return 0;
        }
        int ans = 1;
        boolean findZero = true;
        for (int i = first + 1; i < target.length(); i++) {
            if (findZero && target.charAt(i) == '0') {
                ans++;
                findZero = false;
            }else if (!findZero && target.charAt(i) == '1') {
                findZero = true;
                ans++;
            }
        }
        return ans;
    }

    /**
     * 解答成功:
     * 	执行耗时:6 ms,击败了57.14% 的Java用户
     * 	内存消耗:45.6 MB,击败了21.43% 的Java用户
     * @param target
     * @return
     */
    public int minFlips(String target) {
        int flips = 0;
        char prev = '0';
        int n = target.length();
        for (int i = 0; i < n; i++) {
            char curr = target.charAt(i);
            if (curr != prev) {
                flips++;
                prev = curr;
            }
        }
        return flips;
    }

}
