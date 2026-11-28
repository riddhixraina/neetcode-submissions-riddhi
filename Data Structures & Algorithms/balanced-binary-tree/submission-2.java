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

class Solution {
    private int maxDiff = 0;
    public boolean isBalanced(TreeNode root) {
        //dfsHeight -> get the height of each left subtree and right subtree 
        //lh - rh <= 1
        dfsHeight(root);
        return maxDiff <= 1;
        
    }

    private int dfsHeight(TreeNode root){
        if(root == null) return -1; 
        int lh = 1 + dfsHeight(root.left);
        int rh = 1 + dfsHeight(root.right);
        
        maxDiff = Math.max(maxDiff, Math.abs(lh - rh));
        return Math.max(lh, rh);
    }
}
