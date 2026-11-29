package com.meng.oneday.leetcode.editor.cn;

class LargestInteger2231 {
    /**
     * 解答成功:
     * 	执行耗时:0 ms,击败了100.00% 的Java用户
     * 	内存消耗:41.4 MB,击败了100.00% 的Java用户
     * @param num
     * @return
     */
    public int largestInteger2231(int num) {
        int[] cnts = new int[10];
        int temp = num;
        while (temp > 0) {
            cnts[temp % 10]++;
            temp /= 10;

        }
        int ans = 0;
        int step = 1;
        int odd = 0, even = 1;
        while (num > 0) {
            int cur = num % 10;
            //奇数
            if (cur % 2 == 1){
                while (cnts[even] == 0){
                    even += 2;
                }
                ans += step * even;
                cnts[even]--;
            }else {//偶数
                while (cnts[odd] == 0){
                    odd += 2;
                }
                ans += step * odd;
                cnts[odd]--;
            }
            num /= 10;
            step *= 10;
        }
        return ans;
    }
}
