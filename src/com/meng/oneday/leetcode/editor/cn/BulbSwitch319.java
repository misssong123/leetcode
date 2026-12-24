package com.meng.oneday.leetcode.editor.cn;

class BulbSwitch319 {
    /**
     * 超时
     * @param n
     * @return
     */
    public int bulbSwitch319(int n) {
        if (n <= 1){
            return n;
        }
        int res = 1;
        for (int i = 2 ; i <= n ; i++){
            int cnt = get(i);
            res += cnt % 2 == 0 ? 1 : 0;
        }
        return res;
    }
    private int get(int n){
        int cnt = 1;
        for (int j = 2 ; j <= Math.sqrt(n) ; j++){
            if (n % j == 0){
                cnt += 2;
                if (n / j == j){
                    cnt -= 1;
                }
            }
        }
        return cnt;
    }

    /**
     * 解答成功:
     * 	执行耗时:0 ms,击败了100.00% 的Java用户
     * 	内存消耗:41.6 MB,击败了13.23% 的Java用户
     * @param n
     * @return
     */
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}
