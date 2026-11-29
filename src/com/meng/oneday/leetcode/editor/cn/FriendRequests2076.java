package com.meng.oneday.leetcode.editor.cn;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

class FriendRequests2076 {
    /**
     * 解答成功:
     * 	执行耗时:53 ms,击败了61.90% 的Java用户
     * 	内存消耗:46.2 MB,击败了76.19% 的Java用户
     * @param n
     * @param restrictions
     * @param requests
     * @return
     */
    public boolean[] friendRequests2076(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        boolean[] res = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int x = find(parent, requests[i][0]);
            int y = find(parent, requests[i][1]);
            boolean flag = true;
            for (int[] restriction : restrictions) {
                int u = find(parent, restriction[0]);
                int v = find(parent, restriction[1]);
                if ((u == x && v == y) || (u == y && v == x)) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                parent[x] = y;
            }
            res[i] = flag;
        }
        return res;
    }

    private int find(int[] parent, int i) {
        while (parent[i] != i) {
            parent[i] = parent[parent[i]];
            i = parent[i];
        }
        return i;
    }

    /**
     * 解答成功:
     * 	执行耗时:20 ms,击败了95.24% 的Java用户
     * 	内存消耗:46.7 MB,击败了14.29% 的Java用户
     * @param n
     * @param restrictions
     * @param requests
     * @return
     */
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        // 初始化并查集
        int[] fa = new int[n];
        Arrays.setAll(fa, i -> i); // fa[i] = i
        int[] size = new int[n];
        Arrays.fill(size, 1);

        // ban[i][x] 表示代表元为 i 的连通块不能与代表元为 x 的连通块合并
        Set<Integer>[] ban = new HashSet[n];
        Arrays.setAll(ban, item -> new HashSet<>());
        // 初始化无法合并的连通块
        for (int[] r : restrictions) {
            int x = r[0];
            int y = r[1];
            ban[x].add(y);
            ban[y].add(x); // 双向
        }

        boolean[] ans = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            // 把代表元为 u 的连通块与代表元为 v 的连通块合并
            int u = find(requests[i][0], fa);
            int v = find(requests[i][1], fa);
            if (u == v) { // 已经合并
                ans[i] = true;
                continue;
            }
            if (ban[u].contains(v)) { // 无法合并
                continue;
            }

            // 启发式合并：总是把小的连通块合并到大的连通块
            if (size[u] > size[v]) {
                // 交换 u 和 v
                int tmp = u;
                u = v;
                v = tmp;
            }

            // 把 u 并入 v，那么无法与 u 合并的连通块，也无法与 v 合并
            for (int x : ban[u]) {
                ban[v].add(x);
                ban[x].remove(u); // 删掉旧的
                ban[x].add(v); // 添加新的
            }
            ban[u] = null; // 保证空间复杂度

            fa[u] = v; // 并查集合并
            size[v] += size[u];
            ans[i] = true;
        }
        return ans;
    }

    private int find(int x, int[] fa) {
        if (fa[x] != x) {
            fa[x] = find(fa[x], fa);
        }
        return fa[x];
    }

}
