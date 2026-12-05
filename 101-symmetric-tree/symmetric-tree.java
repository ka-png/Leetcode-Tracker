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
    private boolean helper(TreeNode r1, TreeNode r2) {
        if(r1 == null && r2 == null)
            return true;
        else if(r1 == null || r2 == null)
            return false;
        else if(r1.val != r2.val)
            return false;
        
        return helper(r1.left, r2.right) && helper(r2.left, r1.right);
    }

    public boolean isSymmetric(TreeNode root) {
        return helper(root.left, root.right);
    }
}