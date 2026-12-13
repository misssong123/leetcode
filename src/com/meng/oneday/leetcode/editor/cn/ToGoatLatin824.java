package com.meng.oneday.leetcode.editor.cn;

import java.util.HashSet;
import java.util.Set;

class ToGoatLatin824 {
    /**
     * 解答成功:
     * 	执行耗时:2 ms,击败了95.74% 的Java用户
     * 	内存消耗:42.8 MB,击败了31.91% 的Java用户
     * @param sentence
     * @return
     */
    public String toGoatLatin824(String sentence) {
        StringBuilder sb = new StringBuilder();
        StringBuilder aStrs = new StringBuilder("a");
        String[] words = sentence.split(" ");
        for (String word : words) {
            if (word.charAt(0) == 'a' || word.charAt(0) == 'e' || word.charAt(0) == 'i'
                    || word.charAt(0) == 'o' || word.charAt(0) == 'u' ||
                    word.charAt(0) == 'A' || word.charAt(0) == 'E' || word.charAt(0) == 'I'
                    || word.charAt(0) == 'O' || word.charAt(0) == 'U') {
                sb.append(word).append("ma").append(aStrs).append(" ");
            }else {
                sb.append(word.substring(1)).
                        append(word.charAt(0)).append("ma").append(aStrs).append(" ");
            }
            aStrs.append("a");
        }
        return sb.toString().trim();
    }

    /**
     * 解答成功:
     * 	执行耗时:2 ms,击败了95.74% 的Java用户
     * 	内存消耗:42.5 MB,击败了68.08% 的Java用户
     * @param sentence
     * @return
     */
    public String toGoatLatin(String sentence) {
        Set<Character> vowels = new HashSet<Character>() {{
            add('a');
            add('e');
            add('i');
            add('o');
            add('u');
            add('A');
            add('E');
            add('I');
            add('O');
            add('U');
        }};

        int n = sentence.length();
        int i = 0, cnt = 1;
        StringBuffer ans = new StringBuffer();

        while (i < n) {
            int j = i;
            while (j < n && sentence.charAt(j) != ' ') {
                ++j;
            }

            ++cnt;
            if (cnt != 2) {
                ans.append(' ');
            }
            if (vowels.contains(sentence.charAt(i))) {
                ans.append(sentence.substring(i, j));
            } else {
                ans.append(sentence.substring(i + 1, j));
                ans.append(sentence.charAt(i));
            }
            ans.append('m');
            for (int k = 0; k < cnt; ++k) {
                ans.append('a');
            }

            i = j + 1;
        }

        return ans.toString();
    }

}
