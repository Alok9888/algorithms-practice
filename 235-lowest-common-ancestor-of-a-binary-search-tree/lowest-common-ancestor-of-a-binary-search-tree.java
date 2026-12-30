/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) return null;

        TreeNode ans = root;

        while(true){
            if(p.val > ans.val && q.val > ans.val) ans = ans.right;
            else if(p.val < ans.val && q.val < ans.val) ans = ans.left;
            else break;
        }

        return ans;
    }
}