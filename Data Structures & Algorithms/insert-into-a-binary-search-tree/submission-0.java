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
        if(root==null){return node;}
        TreeNode n = root;

        while(n!=null){
            if(node.val>n.val){
                if(n.right!=null){
                    n = n.right;
                } else{
                    n.right = node;
                    break;
                    
                }

            } else if(node.val<n.val){
               if(n.left!=null){
                    n = n.left;
                } else{
                    n.left = node;
                    break;
                    
                } 
            }
             else{
                root = node;
                break;
             }
        }
        return root;
        

         
    }
}