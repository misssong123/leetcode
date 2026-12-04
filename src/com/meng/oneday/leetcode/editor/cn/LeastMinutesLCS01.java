package com.meng.oneday.leetcode.editor.cn;

class LeastMinutesLCS01 {
    /**
     * 解答成功:
     * 	执行耗时:0 ms,击败了100.00% 的Java用户
     * 	内存消耗:41.7 MB,击败了20.00% 的Java用户
     * @param n
     * @return
     */
    public int leastMinutesLCS01(int n) {
        int res = n;
        int step = 1;
        int rate = 1;
        while (true){
            rate *= 2;
            int temp = step + (n + rate - 1) / rate;
            if(temp >= res){
                break;
            }
            res = temp;
            step ++;
        }
        return res;
    }

    /**
     * 解答成功:
     * 	执行耗时:0 ms,击败了100.00% 的Java用户
     * 	内存消耗:41.7 MB,击败了26.67% 的Java用户
     * @param n
     * @return
     */
    public int leastMinutes(int n) {
        int speed = 1;
        int res = 0;
        while(speed < n){       // 如果不能一分钟下完
            speed = speed<<1;   // 就说明至少需要2分钟
            res++;              // 前一分钟加速后一分钟也能保证下完，如果还下不完重复这个动作
        }
        return res+1;   //最后一分钟下载
    }

}
