package com.meng.oneday.leetcode.editor.cn;

class BinaryGap868 {
    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了28.57% 的Java用户
     * 	内存消耗:41.8 MB,击败了32.14% 的Java用户
     * @param n
     * @return
     */
    public int binaryGap868(int n) {
        String str = Integer.toBinaryString(n);
        int max = 0,left = -1;
        for(int i = 0 ; i < str.length() ; i++){
            if (str.charAt(i) == '1'){
                if (left != -1){
                    max = Math.max(max,i-left);
                }
                left = i;
            }
        }
        return max;
    }

    /**
     * 解答成功:
     * 	执行耗时:0 ms,击败了100.00% 的Java用户
     * 	内存消耗:41.5 MB,击败了89.29% 的Java用户
     * @param n
     * @return
     */
    public int binaryGap(int n) {
        int ans = 0;
        n /= (n & -n) * 2; // 去掉 n 末尾的 100..0
        while (n > 0) {
            int gap = Integer.numberOfTrailingZeros(n) + 1;
            ans = Math.max(ans, gap);
            n >>= gap; // 去掉 n 末尾的 100..0
        }
        return ans;
    }

}
