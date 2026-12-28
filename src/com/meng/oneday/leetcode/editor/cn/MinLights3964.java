package com.meng.oneday.leetcode.editor.cn;

import java.util.ArrayDeque;
import java.util.Deque;

class MinLights3964 {
    /**
     * 解答成功:
     * 	执行耗时:36 ms,击败了5.75% 的Java用户
     * 	内存消耗:201.3 MB,击败了5.75% 的Java用户
     * @param lights
     * @return
     */
    public int minLights3964(int[] lights) {
        Deque<Integer> deque = new ArrayDeque<>();
        //统计为被照亮的位置
        int len = lights.length;
        for (int i = 0; i < len; i++) {
            if(lights[i] == 0){
                if (!deque.isEmpty() && lights[deque.peekLast()] > 0
                        && lights[deque.peekLast()] + deque.peekLast() >= i){
                    continue;
                }
                //无法照亮其他位置
                if (!deque.isEmpty() && lights[deque.peekLast()] > 0){
                    deque.pollLast();
                }
                deque.addLast(i);
            }else {
                int val = lights[i];
                //弹出可以被照亮位置或者能被当前照亮范围覆盖
                while (!deque.isEmpty() && ((lights[deque.peekLast()] == 0
                        && deque.peekLast() + val >= i)||
                        (lights[deque.peekLast()] > 0 && lights[deque.peekLast()] + deque.peekLast() <= i + val)
                    )){
                    deque.pollLast();
                }
                //当前照亮范围已被覆盖
                if (!deque.isEmpty() && lights[deque.peekLast()] > 0){
                    continue;
                }
                deque.addLast(i);
            }
        }
        //判断最后一个位置是否被照亮
        while (!deque.isEmpty() && lights[deque.peekLast()] > 0){
            deque.pollLast();
        }
        int res = 0;
        while (!deque.isEmpty()){
            res++;
            Integer index = deque.peek();
            while (!deque.isEmpty() && deque.peek() - 2 <= index){
                deque.poll();
            }
        }
        return res;
    }

    /**
     * 解答成功:
     * 	执行耗时:8 ms,击败了97.70% 的Java用户
     * 	内存消耗:189.9 MB,击败了22.99% 的Java用户
     * @param lights
     * @return
     */
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                // 照亮 [max(i-v, 0), min(i+v, n-1)]
                diff[Math.max(i - v, 0)] += 1;
                diff[Math.min(i + v + 1, n)] -= 1;
            }
        }

        int ans = 0;
        int sumD = 0;
        for (int i = 0; i < n; i++) {
            sumD += diff[i];
            if (sumD == 0) {
                // 在 i+1 装一个灯泡，照亮 [i, i+2]
                ans += 1;
                sumD += 1; // diff[i]++ 直接更新到 sumD 中
                diff[Math.min(i + 3, n)] -= 1;
            }
        }
        return ans;
    }

}
