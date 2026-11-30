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

    public int kthSmallest(TreeNode root, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        inOrderTraversal(root, minHeap);
        for(int i = 1; i < k; i++){
            minHeap.poll();
        }
        return minHeap.peek();

    }

    private void inOrderTraversal(TreeNode node, PriorityQueue<Integer> minHeap){
        //basecase
        if(node == null) return;
        inOrderTraversal(node.left, minHeap);

        minHeap.offer(node.val);

        inOrderTraversal(node.right, minHeap);
    }
}
