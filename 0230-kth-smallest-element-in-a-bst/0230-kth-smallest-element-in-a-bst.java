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
    int ans = 0;
    int count = 0;
    void inOrder(TreeNode root) {
        if (root == null || count <= 0) {    return;    }
        inOrder(root.left);
        count--;
        if (count == 0) {
            ans = root.val;
            return;
        }
        inOrder(root.right);
    }
    public int kthSmallest(TreeNode root, int k) {
        count = k;
        inOrder(root);
        return ans;
    }
}
