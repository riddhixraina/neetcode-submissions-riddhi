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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // if(root == null) return null;

        // if(p.val < root.val && q.val < root.val) return lowestCommonAncestor(root.left, p, q);
        // if(p.val > root.val && q.val > root.val) return lowestCommonAncestor(root.right, p, q);

        // return root;

        TreeNode node = root;
        while(node!=null){
            if(p.val < node.val && q.val < node.val) node = node.left; //both smaller
            else if(p.val > node.val && q.val > node.val) node = node.right; //both bigger
            else return node; //split here or node is p / q
        }
        return null;
    }
}
