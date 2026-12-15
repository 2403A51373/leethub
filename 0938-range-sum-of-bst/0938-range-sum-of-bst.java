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
    int s = 0;
    void sum(TreeNode root , int l , int h){
        if(root == null){ return;}
        if(root.val <= h && root.val >= l){    s = s + root.val;    }
        sum(root.left , l  , h);
        sum(root.right , l , h);
    }
    public int rangeSumBST(TreeNode root, int low, int high) {
        sum(root , low , high);
        return s;
    }
}