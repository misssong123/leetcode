package com.meng.oneday.leetcode.editor.cn;

import java.util.Set;

class CountPrimeSetBits762 {
    /**
     * 解答成功:
     * 	执行耗时:7 ms,击败了51.72% 的Java用户
     * 	内存消耗:41.7 MB,击败了46.55% 的Java用户
     * @param left
     * @param right
     * @return
     */
    public int countPrimeSetBits762(int left, int right) {
        int res = 0;
        for (int i = left; i <= right; i++) {
            if (isPrime(Integer.bitCount(i))) {
                res++;
            }
        }
        return res;
    }
    public  boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    private static final Set<Integer> primes = Set.of(2, 3, 5, 7, 11, 13, 17, 19);

    /**
     * 解答成功:
     * 	执行耗时:8 ms,击败了46.55% 的Java用户
     * 	内存消耗:41.7 MB,击败了41.38% 的Java用户
     * @param left
     * @param right
     * @return
     */
    public int countPrimeSetBitsOther(int left, int right) {
        int ans = 0;
        for (int x = left; x <= right; x++) {
            if (primes.contains(Integer.bitCount(x))) {
                ans++;
            }
        }
        return ans;
    }
}
