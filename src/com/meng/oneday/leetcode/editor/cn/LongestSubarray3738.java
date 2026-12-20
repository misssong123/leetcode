package com.meng.oneday.leetcode.editor.cn;

class LongestSubarray3738 {
    /**
     * 解答成功:
     * 	执行耗时:14 ms,击败了58.33% 的Java用户
     * 	内存消耗:114.8 MB,击败了80.56% 的Java用户
     * @param nums
     * @return
     */
    public int longestSubarray(int[] nums) {
        int len = nums.length;
        if (len == 1){
            return 1;
        }
        int res = 2;
        //后缀
        int[] suf = new int[nums.length];
        suf[len-1] = 1;
        for (int i = nums.length - 2; i > 0; i--) {
            if (nums[i] <= nums[i+1]){
                suf[i] = suf[i+1] + 1;
                res = Math.max(res,suf[i]+1);
            }else {
                suf[i] = 1;
            }
        }
        //前缀
        int pre = 1;
        for (int i = 1; i < nums.length -1; i++) {
            if (nums[i-1] <= nums[i+1]){
                res = Math.max(res,pre+1 + suf[i+1]);
            }
            if (nums[i-1] <= nums[i]){
                pre++;
                res = Math.max(res,pre+1);
            }else {
                pre = 1;
            }
        }
        return res;
    }
    /**
     * 思路错误
     * @param nums
     * @return
     */
    public int longestSubarrayError(int[] nums) {
        int ans = 0 , n = nums.length;
        //以每个节点为起点
        for(int i = 0 ; i < n ; i++){
            //当前节点已经被参与计算
            if (i >0 && nums[i] >= nums[i-1]){
                continue;
            }
            int cnt = 0;
            boolean flag = false;
            for (int j = i ; j < n ; j++){
                if (j == i || nums[j] >= nums[j-1]){
                    cnt++;
                    continue;
                }
                if (flag){
                    break;
                }
                cnt++;
                flag = true;
                //判断当前阶段是不是最后一位
                if (j == n-1){
                    break;
                }
                if (nums[j+1] >= nums[j-1]){
                    cnt++;
                    j++;
                }else {
                    break;
                }
            }
            ans = Math.max(cnt,ans);
        }
        return ans;
    }

    /**
     * 解答成功:
     * 	执行耗时:14 ms,击败了61.54% 的Java用户
     * 	内存消耗:114.8 MB,击败了90.38% 的Java用户
     * @param nums
     * @return
     */
    public int longestSubarrayOther(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return 1;
        }

        int[] suf = new int[n];
        suf[n - 1] = 1;
        int ans = 2;
        for (int i = n - 2; i > 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suf[i] = suf[i + 1] + 1;
                ans = Math.max(ans, suf[i] + 1); // 把 nums[i-1] 拼在 suf[i] 前面
            } else {
                suf[i] = 1;
            }
        }

        int pre = 1;
        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, pre + 1 + suf[i + 1]); // 替换 nums[i]
            }
            if (nums[i - 1] <= nums[i]) {
                pre++;
                ans = Math.max(ans, pre + 1); // 把 nums[i+1] 拼在 pre 后面
            } else {
                pre = 1;
            }
        }
        return ans;
    }

}
