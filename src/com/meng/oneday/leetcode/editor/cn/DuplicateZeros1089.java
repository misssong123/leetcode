package com.meng.oneday.leetcode.editor.cn;

class DuplicateZeros1089 {
    /**
     * 解答成功:
     * 	执行耗时:0 ms,击败了100.00% 的Java用户
     * 	内存消耗:46.3 MB,击败了12.50% 的Java用户
     * @param arr
     */
    public void duplicateZeros1089(int[] arr) {
        int[] temp = new int[arr.length];
        System.arraycopy(arr,0,temp,0,arr.length);
        int index = 0 ;
        for (int i = 0; i < arr.length && index < arr.length ; i++) {
            arr[index++] = temp[i];
            if (temp[i] == 0 && index < arr.length){
                arr[index++] = 0;
            }
        }
    }

    /**
     * 解答成功:
     * 	执行耗时:1 ms,击败了93.75% 的Java用户
     * 	内存消耗:46.3 MB,击败了18.36% 的Java用户
     * @param arr
     */
    public void duplicateZeros(int[] arr) {
        int n = arr.length;
        int top = 0;
        int i = -1;
        while (top < n) {
            i++;
            if (arr[i] != 0) {
                top++;
            } else {
                top += 2;
            }
        }
        int j = n - 1;
        if (top == n + 1) {
            arr[j] = 0;
            j--;
            i--;
        }
        while (j >= 0) {
            arr[j] = arr[i];
            j--;
            if (arr[i] == 0) {
                arr[j] = arr[i];
                j--;
            }
            i--;
        }
    }

}
