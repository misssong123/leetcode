package com.meng.oneday.leetcode.editor.cn;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class FindRestaurant599 {
    /**
     * 解答成功:
     * 	执行耗时:9 ms,击败了69.49% 的Java用户
     * 	内存消耗:47.2 MB,击败了5.08% 的Java用户
     * @param list1
     * @param list2
     * @return
     */
    public String[] findRestaurant599(String[] list1, String[] list2) {
        List<String> list = new ArrayList<>();
        int min = Integer.MAX_VALUE;
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < list1.length; i++) {
            map.put(list1[i], i);
        }
        for (int i = 0; i < list2.length; i++) {
            if (map.containsKey(list2[i])) {
                int sum = i + map.get(list2[i]);
                if (sum < min) {
                    min = sum;
                    list.clear();
                    list.add(list2[i]);
                }else if (sum == min) {
                    list.add(list2[i]);
                }
            }
        }
        return list.toArray(new String[0]);
    }
}
