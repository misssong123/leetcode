package com.meng.oneday.leetcode.editor.cn;

import java.util.PriorityQueue;

class MaximumSaleItems3946 {
    /**
     * 解答成功:
     * 	执行耗时:70 ms,击败了16.50% 的Java用户
     * 	内存消耗:46.6 MB,击败了14.39% 的Java用户
     * @param items
     * @param budget
     * @return
     */
    public int maximumSaleItems3946(int[][] items, int budget) {
        int len = items.length;
        PriorityQueue<int[]> queue = new PriorityQueue<>((a,b)->{
            double avg1 = (a[0]*1.0)/a[1];
            double avg2 = (b[0]*1.0)/b[1];
            return Double.compare(avg1,avg2);
        });
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < len ; i++){
            int cnt = 1;
            for (int j = 0; j < len; j++){
                if (i == j){
                    continue;
                }
                if(items[j][0] % items[i][0] == 0){
                    cnt++;
                }
            }
            queue.add(new int[]{items[i][1], cnt});
            min = Math.min(min,items[i][1]);
        }
        int res = 0;
        while(!queue.isEmpty()){
            int[] cur = queue.poll();
            //超过预算
            if (budget >= cur[0]){
                continue;
            }
            //超过最小物品
            if(cur[0] > min * cur[1]){
                break;
            }
            budget -= cur[0];
            res += cur[1];
        }
        res += budget / min;
        return res;
    }

    /**
     * 解答成功:
     * 	执行耗时:61 ms,击败了57.69% 的Java用户
     * 	内存消耗:46.2 MB,击败了75.64% 的Java用户
     * @param items
     * @param budget
     * @return
     */
    public int maximumSaleItems(int[][] items, int budget) {
        int[] f = new int[budget + 1];
        int minPrice = Integer.MAX_VALUE;

        for (int[] p : items) {
            int factor = p[0], price = p[1];
            minPrice = Math.min(minPrice, price);

            int cnt = 0; // 统计 factor 的倍数（包括 factor）
            for (int[] q : items) {
                if (q[0] % factor == 0) {
                    cnt++;
                }
            }

            // 视作一个体积为 price，价值为 cnt 的物品
            for (int j = budget; j >= price; j--) {
                f[j] = Math.max(f[j], f[j - price] + cnt);
            }
        }

        int ans = 0;
        for (int i = 0; i <= budget; i++) {
            ans = Math.max(ans, f[i] + (budget - i) / minPrice);
        }
        return ans;
    }




}
