package com.meng.oneday.leetcode.editor.cn;

class LongestArithmetic3872 {
    /**
     * 解答成功:
     * 	执行耗时:19 ms,击败了76.32% 的Java用户
     * 	内存消耗:162.3 MB,击败了28.95% 的Java用户
     * @param nums
     * @return
     */
    public int longestArithmetic3872(int[] nums) {
        int len = nums.length;
        int[] pre = new int[len];
        //前缀
        for (int i = 0 ; i < len ; i++){
            if (i > 1){
                if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]){
                    pre[i] = pre[i - 1] + 1;
                }else {
                    pre[i] = 2;
                }
            }else {
                pre[i] = i + 1;
            }
        }
        int[] suf = new int[len];
        //后缀
        int ans = 0;
        for (int i = len - 1 ; i >= 0 ; i--){
            int p = i > 0 ? pre[i - 1] : 0;
            int n = i < len - 1 ? suf[i + 1] : 0;
            if(i > 0 && i < len - 1){
                if(i > 1 && i < len -2){
                    int diff1 = nums[i-2] - nums[i-1];
                    int diff2 = nums[i+1] - nums[i+2];
                    int diff3 = nums[i-1] - nums[i+1];
                    if (diff1 == diff2 && diff1 * 2 == diff3){
                        ans = Math.max(ans,p + n + 1);
                    }else {
                        int preM = p + (diff1 * 2 == diff3 ? 2 : 1);
                        int sufM = n + (diff2 * 2 == diff3 ? 2 : 1);
                        ans = Math.max(ans,Math.max(preM,sufM));
                    }
                }else if(i > 1){
                    int diff = nums[i-2] - nums[i-1];
                    int cnt =  (nums[i-1] - nums[i+1] == 2 * diff)? 2 : 1;
                    ans = Math.max(ans,p + cnt);
                }else {
                    int diff = nums[i+1] - nums[i+2];
                    int cnt =  (nums[i-1] - nums[i+1] == 2 * diff)? 2 : 1;
                    ans = Math.max(ans,n + cnt);
                }
            }else {
                ans = Math.max(ans,Math.max(p,n)+1);
            }
            //后缀统计
            if (i < len - 2){
                if (nums[i] - nums[i + 1] == nums[i +1] - nums[i + 2]){
                    suf[i] = suf[i + 1] + 1;
                }else {
                    suf[i] = 2;
                }
            }else {
                suf[i] = len - i;
            }
        }
        return ans;
    }

    /**
     * 解答成功:
     * 	执行耗时:29 ms,击败了47.37% 的Java用户
     * 	内存消耗:161.5 MB,击败了44.74% 的Java用户
     * @param nums
     * @return
     */
    public int longestArithmetic(int[] nums) {
        int[] pre = calc(nums);
        int ans = 0;
        for (int x : pre) {
            ans = Math.max(ans, x);
        }
        ans++;

        int n = nums.length;
        if (ans >= n) { // 整个数组是等差的，或者修改端点元素后是等差的
            return n;
        }

        reverse(nums);
        int[] suf = calc(nums);
        reverse(suf);
        reverse(nums);
        // 注意 max(pre) == max(suf)，无需重复计算

        for (int i = 1; i < n - 1; i++) {
            // 把 nums[i] 改成 d2 / 2
            int d2 = nums[i + 1] - nums[i - 1];
            if (d2 % 2 != 0) { // d2 / 2 必须是整数
                continue;
            }

            boolean okLeft = i > 1 && nums[i - 1] - nums[i - 2] == d2 / 2;
            boolean okRight = i + 2 < n && nums[i + 2] - nums[i + 1] == d2 / 2;

            if (okLeft && okRight) {
                ans = Math.max(ans, pre[i - 1] + 1 + suf[i + 1]);
            } else if (okLeft) {
                ans = Math.max(ans, pre[i - 1] + 2);
            } else if (okRight) {
                ans = Math.max(ans, suf[i + 1] + 2);
            }
        }

        return ans;
    }

    private int[] calc(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n];
        pre[0] = 1;
        pre[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i - 2] + nums[i] == nums[i - 1] * 2) { // 三个数等差
                pre[i] = pre[i - 1] + 1;
            } else {
                pre[i] = 2;
            }
        }
        return pre;
    }

    private void reverse(int[] a) {
        for (int i = 0, j = a.length - 1; i < j; i++, j--) {
            int tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }
    }

}
