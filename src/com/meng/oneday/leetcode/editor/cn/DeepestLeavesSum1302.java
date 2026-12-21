package com.meng.oneday.leetcode.editor.cn;

import com.meng.algorithm.TreeNode;

import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class DeepestLeavesSum1302 {
    /**
     * 解答成功:
     * 	执行耗时:10 ms,击败了10.53% 的Java用户
     * 	内存消耗:47.5 MB,击败了53.68% 的Java用户
     * @param root
     * @return
     */
    public int deepestLeavesSum1302(TreeNode root) {
        List<TreeNode> pre = new ArrayList<>();
        List<TreeNode> next = new ArrayList<>();
        pre.add(root);
        while (true){
            for (TreeNode node : pre) {
                if (node.left!=null){
                    next.add(node.left);
                }
                if (node.right!=null){
                    next.add(node.right);
                }
            }
            if (next.isEmpty()){
                break;
            }
            pre = next;
            next = new ArrayList<>();
        }
        int sum = 0;
        for (TreeNode node : pre) {
            sum += node.val;
        }
        return sum;
    }

    /**
     * 解答成功:
     * 	执行耗时:19 ms,击败了10.53% 的Java用户
     * 	内存消耗:48.1 MB,击败了5.26% 的Java用户
     * @param root
     * @return
     */
    public int deepestLeavesSum(TreeNode root) {
        Map<Integer, Integer> map = new HashMap<>();
        Deque<TreeNode> d = new ArrayDeque<>();
        d.addLast(root);
        int depth = 0;
        while (!d.isEmpty()) {
            int sz = d.size();
            while (sz-- > 0) {
                TreeNode node = d.pollFirst();
                map.put(depth, map.getOrDefault(depth, 0) + node.val);
                if (node.left != null) d.addLast(node.left);
                if (node.right != null) d.addLast(node.right);
            }
            depth++;
        }
        return map.get(depth - 1);
    }

}
