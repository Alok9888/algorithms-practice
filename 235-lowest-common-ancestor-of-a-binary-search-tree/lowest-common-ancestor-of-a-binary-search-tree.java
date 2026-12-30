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

        TreeNode temp = root;

        while(true){
            if(p.val > temp.val && q.val > temp.val) temp = temp.right;
            else if(p.val < temp.val && q.val < temp.val) temp = temp.left;
            else break;
        }

        return temp;
    }
}