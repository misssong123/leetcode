package com.meng.oneday.leetcode.editor.cn;

class MaxProduct3536 {
    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:42.2 MB,击败了30.30% 的Java用户
     * @param n
     * @return
     */
    public int maxProduct3536(int n) {
        int[] cnts = new int[10];
        while (n != 0) {
            cnts[n % 10]++;
            n /= 10;
        }
        int one = 0,two =0;
        for (int i = 9; i >= 0; i--) {
            if (cnts[i] > 0) {
                if (one == 0) {
                    one = i;
                    if (cnts[i] > 1){
                        two = i;
                        break;
                    }
                }else {
                    two = i;
                    break;
                }
            }
        }
        return one*two;
    }

    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了100.00% 的Java用户
     * 	内存消耗:42.1 MB,击败了39.39% 的Java用户
     * @param n
     * @return
     */
    public int maxProduct(int n) {
        int mx = 0;
        int mx2 = 0;
        while (n > 0) {
            int d = n % 10;
            if (d > mx) {
                mx2 = mx;
                mx = d;
            } else if (d > mx2) {
                mx2 = d;
            }
            n /= 10;
        }
        return mx * mx2;
    }
}
