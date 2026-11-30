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
    private int k;
    private int answer;
    public int kthSmallest(TreeNode root, int k) {
        this.k = k;
        //PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        inOrderTraversal(root);
        return answer;
        // for(int i = 1; i < k; i++){
        //     minHeap.poll();
        // }
        //return minHeap.peek();

    }

    private void inOrderTraversal(TreeNode node){
        //basecase
        if(node == null) return;
        inOrderTraversal(node.left);

        //minHeap.offer(node.val);
        k--;
        if(k==0){
            answer = node.val;
            return;
        }

        inOrderTraversal(node.right);
    }
}
