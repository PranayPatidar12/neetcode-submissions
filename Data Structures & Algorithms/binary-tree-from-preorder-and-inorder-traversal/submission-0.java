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
    HashMap<Integer, Integer> map = new HashMap<>();
    int preidx = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i = 0; i<inorder.length; i++){
            map.put(inorder[i], i);
        }
        return dfs(preorder, 0, inorder.length-1);
        
    }

    public TreeNode dfs(int[] preorder, int left, int right){
        if(left>right){return null;}

       int rootval = preorder[preidx++];
       TreeNode root = new TreeNode(rootval);
       int mid = map.get(rootval);

        root.left = dfs(preorder, left, mid-1);
        root.right = dfs(preorder, mid+1,right);
        return root;
    }
}