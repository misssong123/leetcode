package com.meng.oneday.leetcode.editor.cn;

class TrafficSignal3894 {
    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了60.71% 的Java用户
     * 	内存消耗:42.9 MB,击败了42.86% 的Java用户
     * @param timer
     * @return
     */
    public String trafficSignal3894(int timer) {
        if(timer == 0){
            return "Green";
        }else if (timer == 30){
            return "Orange";
        }else if(timer > 30  && timer <= 90){
            return "Red";
        }
        return "Invalid";
    }

    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了60.71% 的Java用户
     * 	内存消耗:43 MB,击败了21.43% 的Java用户
     * @param timer
     * @return
     */
    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        }
        if (timer == 30) {
            return "Orange";
        }
        if (30 < timer && timer <= 90) {
            return "Red";
        }
        return "Invalid";
    }

}
