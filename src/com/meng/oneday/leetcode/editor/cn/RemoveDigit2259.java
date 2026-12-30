package com.meng.oneday.leetcode.editor.cn;

class RemoveDigit2259 {
    /**
     * 解答成功:
     * 	执行耗时:2 ms,击败了47.06% 的Java用户
     * 	内存消耗:42.8 MB,击败了41.18% 的Java用户
     * @param number
     * @param digit
     * @return
     */
    public String removeDigit2259(String number, char digit) {
        String res = "";
        for (int i = 0; i < number.length(); i++) {
            if (number.charAt(i) == digit) {
                String temp = number.substring(0, i) + number.substring(i + 1);
                if (res.isEmpty() || temp.compareTo(res) > 0) {
                    res = temp;
                }
            }
        }
        return res;
    }

    /**
     * 解答成功:
     * 	执行耗时:2 ms,击败了47.06% 的Java用户
     * 	内存消耗:42.9 MB,击败了35.29% 的Java用户
     * @param number
     * @param digit
     * @return
     */
    public String removeDigit(String number, char digit) {
        String best = null;
        for (int i = 0; i < number.length(); i++) {
            if (number.charAt(i) == digit) {
                String candidate = number.substring(0, i) + number.substring(i + 1);
                if (best == null || candidate.compareTo(best) > 0) {
                    best = candidate;
                }
            }
        }
        return best;
    }
}
