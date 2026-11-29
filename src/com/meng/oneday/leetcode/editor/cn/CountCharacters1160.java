package com.meng.oneday.leetcode.editor.cn;

import java.util.HashMap;
import java.util.Map;

class CountCharacters1160 {
    /**
     * 解答成功:
     * 	执行耗时:6 ms,击败了70.42% 的Java用户
     * 	内存消耗:46.9 MB,击败了18.31% 的Java用户
     * @param words
     * @param chars
     * @return
     */
    public int countCharacters1160(String[] words, String chars) {
        int[] charCount = new int[26];
        for (char c : chars.toCharArray()) {
            charCount[c - 'a']++;
        }
        int res = 0;
        for (String word : words) {
            int[] wordCount = new int[26];
            boolean flag = true;
            for (char c : word.toCharArray()) {
                int index = c - 'a';
                if (wordCount[index] >= charCount[index]) {
                    flag = false;
                    break;

                }
                wordCount[index]++;
            }
            if (flag) {
                res += word.length();
            }
        }
        return res;
    }

    /**
     * 解答成功:
     * 	执行耗时:53 ms,击败了14.08% 的Java用户
     * 	内存消耗:47.2 MB,击败了5.63% 的Java用户
     * @param words
     * @param chars
     * @return
     */
    public int countCharacters(String[] words, String chars) {
        Map<Character, Integer> charsCnt = new HashMap<Character, Integer>();
        int length = chars.length();
        for (int i = 0; i < length; ++i) {
            char c = chars.charAt(i);
            charsCnt.put(c, charsCnt.getOrDefault(c, 0) + 1);
        }
        int ans = 0;
        for (String word : words) {
            Map<Character, Integer> wordCnt = new HashMap<Character, Integer>();
            int wordLength = word.length();
            for (int i = 0; i < wordLength; ++i) {
                char c = word.charAt(i);
                wordCnt.put(c, wordCnt.getOrDefault(c, 0) + 1);
            }
            boolean isAns = true;
            for (int i = 0; i < wordLength; ++i) {
                char c = word.charAt(i);
                if (charsCnt.getOrDefault(c, 0) < wordCnt.getOrDefault(c, 0)) {
                    isAns = false;
                    break;
                }
            }
            if (isAns) {
                ans += word.length();
            }
        }
        return ans;
    }

}
