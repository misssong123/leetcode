package com.meng.oneday.leetcode.editor.cn;

import java.util.*;

class WatchedVideosByFriends1311 {
    /**
     * 解答成功:
     * 	执行耗时:34 ms,击败了60.78% 的Java用户
     * 	内存消耗:46.8 MB,击败了72.55% 的Java用户
     * @param watchedVideos
     * @param friends
     * @param id
     * @param level
     * @return
     */
    public List<String> watchedVideosByFriends1311(List<List<String>> watchedVideos,
                                               int[][] friends, int id, int level) {
        int n = watchedVideos.size();
        //构建路径
        boolean[][] path = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            for (int f : friends[i]){
                path[i][f] = true;
                path[f][i] = true;
            }
        }
        boolean[] visited = new boolean[n];
        int index = 0;
        visited[id] = true;
        List<Integer> pre = new ArrayList<>();
        pre.add(id);
        while (index < level){
            List<Integer> cur = new ArrayList<>();
            for (int i : pre){
                for (int j = 0; j < n; j++){
                    if (path[i][j] && !visited[j]){
                        visited[j] = true;
                        cur.add(j);
                    }
                }
            }
            pre = cur;
            index++;
        }
        Map<String,Integer> map = new HashMap<>();
        for (int i : pre){
            for (String s : watchedVideos.get(i)){
                map.put(s,map.getOrDefault(s,0)+1);
            }
        }
        List<String> res = new ArrayList<>(map.keySet());
        res.sort((o1,o2)->{
            if (Objects.equals(map.get(o1), map.get(o2))){
                return o1.compareTo(o2);
            }
            return map.get(o1) - map.get(o2);
        });
        return res;
    }

    /**
     * 解答成功:
     * 	执行耗时:50 ms,击败了7.84% 的Java用户
     * 	内存消耗:52.8 MB,击败了5.88% 的Java用户
     * @param watchedVideos
     * @param friends
     * @param id
     * @param level
     * @return
     */
    public List<String> watchedVideosByFriends(List<List<String>> watchedVideos, int[][] friends, int id, int level) {
        // map: 记录电影个数；vis 标记已访问过的节点
        HashMap<String, Integer> map = new HashMap<>();
        int n = friends.length;
        boolean[] vis = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(id);
        queue.offer(-1);
        vis[id] = true;
        int l = 0;
        while (!queue.isEmpty()){
            int poll = queue.poll();
            // 哨兵，控制记录在那一层
            if(poll == -1){
                l++;
                queue.offer(-1);
                if(l == level){
                    break;
                }
                continue;
            }
            for (int f : friends[poll]) {
                if(!vis[f]){
                    vis[f] = true;
                    queue.offer(f);
                    // 添加电影
                    if(l == level - 1){
                        for (String s : watchedVideos.get(f)) {
                            map.merge(s, 1, Integer::sum);
                        }
                    }
                }
            }
        }
        // 将map.key排序即得到结果
        List<String> ans = new ArrayList<>(map.keySet());
        ans.sort(Comparator.comparingInt((String a) -> map.get(a)).thenComparing(a -> a));

        return ans;
    }
}
