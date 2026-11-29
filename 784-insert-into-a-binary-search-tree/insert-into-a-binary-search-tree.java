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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode node = new TreeNode(val);
        if(root == null){
            root = node;
            return root;
        }  

        TreeNode temp = root;

        while(true){
            if(temp.val < val){
                if(temp.right == null){
                    temp.right = node;
                    return root;
                }
                temp = temp.right;
            }else if(temp.val == val){
                return root;
            }else{
                if(temp.left == null){
                    temp.left = node;
                    return root;
                }
                temp = temp.left;
            }
        }
    }
}