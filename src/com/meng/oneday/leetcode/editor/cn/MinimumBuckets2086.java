package com.meng.oneday.leetcode.editor.cn;

class MinimumBuckets2086 {
    /**
     * 解答成功:
     * 	执行耗时:5 ms,击败了30.77% 的Java用户
     * 	内存消耗:46.1 MB,击败了61.54% 的Java用户
     * @param hamsters
     * @return
     */
    public int minimumBuckets2086(String hamsters) {
        if (hamsters.contains("HHH")){
            return -1;
        }
        char[] chars = hamsters.toCharArray();
        int res = 0;
        for(int i = 0; i < chars.length; i++){
            if (chars[i] == 'H'){
                //前一个桶已添加食物
                if (i > 0 && chars[i-1] == 'F'){
                    continue;
                }
                //后一个桶已添加食物
                if (i < chars.length - 1 && chars[i+1] == '.'){
                    chars[i+1] = 'F';
                    res++;
                    i++;
                    continue;
                }
                if (i >0 && chars[i-1] == '.'){
                    chars[i-1] = 'F';
                    res++;
                    continue;
                }
                return -1;
            }
        }
        return res;
    }

    /**
     * 解答成功:
     * 	执行耗时:26 ms,击败了7.69% 的Java用户
     * 	内存消耗:46.5 MB,击败了7.69% 的Java用户
     * @param hamsters
     * @return
     */
    public int minimumBucketsOther1(String hamsters) {
        if (("H" + hamsters + "H").contains("HHH")) {
            return -1;
        }
        return hamsters.replace(".", "").length() // 'H' 的个数
                - (hamsters.split("H\\.H", -1).length - 1); // "H.H" 的个数
    }

    /**
     * 解答成功:
     * 	执行耗时:4 ms,击败了100.00% 的Java用户
     * 	内存消耗:46.1 MB,击败了61.54% 的Java用户
     * @param hamsters
     * @return
     */
    public int minimumBuckets(String hamsters) {
        char[] s = hamsters.toCharArray();
        int lastFood = -2; // 上一个食物桶的位置
        int ans = 0;
        for (int i = 0; i < s.length; i++) {
            if (s[i] == '.') {
                continue;
            }
            // 仓鼠
            if (lastFood == i - 1) {
                // 左侧有食物桶，嚼嚼嚼
            } else if (i < s.length - 1 && s[i + 1] == '.') { // 先考虑在右侧放食物桶
                lastFood = i + 1;
                ans++;
            } else if (i > 0 && s[i - 1] == '.') { // 再考虑在左侧放食物桶
                ans++; // 无需记录 lastFood（太远了）
            } else { // 饿死了 X_X
                return -1;
            }
        }
        return ans;
    }

}
