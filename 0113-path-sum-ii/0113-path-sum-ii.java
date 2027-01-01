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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans=new ArrayList<>();
        dfs(root,targetSum ,new ArrayList<>(),ans);
        return ans;
    }

    public void dfs(TreeNode root,int target,List<Integer> curr, List<List<Integer>> ans){
        if(root ==null){
            return;
        }

        curr.add(root.val);
        if(root.left ==null && root.right ==null && target== root.val){
            ans.add(new ArrayList<>(curr));
        }
        else{
            int rem= target- root.val;
            dfs(root.left,rem,curr,ans);
            dfs(root.right,rem,curr,ans);
        }
        curr.remove(curr.size() - 1);
    }
}