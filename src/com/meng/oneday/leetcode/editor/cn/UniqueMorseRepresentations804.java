package com.meng.oneday.leetcode.editor.cn;

import java.util.HashSet;
import java.util.Set;

class UniqueMorseRepresentations804 {
    /**
     * 解答成功:
     * 	执行耗时:2 ms,击败了100.00% 的Java用户
     * 	内存消耗:42.5 MB,击败了77.78% 的Java用户
     * @param words
     * @return
     */
    public int uniqueMorseRepresentations804(String[] words) {
        String[] morse = {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        Set<String> set = new HashSet<>();
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            for (char c : word.toCharArray()) {
                sb.append(morse[c-'a']);
            }
            set.add(sb.toString());
            sb.delete(0,sb.length());
        }
        return set.size();
    }
}
