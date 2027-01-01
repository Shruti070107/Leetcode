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
    HashMap <Integer,Integer> map=new HashMap<>();
    int preInd=0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {    
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i] ,i);
        }

        int n= inorder.length;
        return helper(preorder,inorder,0,n-1);
    }
    public TreeNode helper(int[] preorder,int[] inorder,int inlow,int inhigh){
        if(inlow>inhigh){
            return null;
        }
        int val=preorder[preInd];
        TreeNode root=new TreeNode(val);
        preInd++;

        int i=map.get(val);
        root.left=helper(preorder, inorder, inlow,i-1);
        root.right=helper(preorder,inorder,i+1,inhigh);

        return root;
    }
}