package com.meng.oneday.leetcode.editor.cn;

import java.util.HashMap;
import java.util.Map;

/**
 * 解答成功:
 * 	执行耗时:124 ms,击败了37.50% 的Java用户
 * 	内存消耗:84.6 MB,击败了43.75% 的Java用户
 */
class Cashier1357 {
    Map<Integer, Integer> map = new HashMap<>();
    int cnt = 0;
    int n;
    int discount;
    public Cashier1357(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        cnt++;
        double sum = 0;
        for (int i = 0; i < product.length; i++) {
            sum += map.get(product[i]) * amount[i];
        }
        if(cnt == n){
            sum = sum - sum * discount / 100;
            cnt = 0;
        }
        return sum;
    }
}

/**
 * 解答成功:
 * 	执行耗时:156 ms,击败了6.25% 的Java用户
 * 	内存消耗:85.3 MB,击败了6.25% 的Java用户
 */
class Cashier {
    private final Map<Integer, Integer> productToPrice = new HashMap<>();
    private final int n;
    private final double discount;
    private int customers = 0; // 顾客个数

    public Cashier(int n, int discount, int[] products, int[] prices) {
        for (int i = 0; i < products.length; i++) {
            productToPrice.put(products[i], prices[i]);
        }
        this.n = n;
        this.discount = 1 - discount / 100.0;
    }

    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        for (int i = 0; i < product.length; i++) {
            bill += productToPrice.get(product[i]) * amount[i];
        }

        customers++;
        if (customers % n == 0) { // 第 n,2n,3n,... 个顾客会得到 discount 的折扣
            bill *= discount;
        }

        return bill;
    }
}
