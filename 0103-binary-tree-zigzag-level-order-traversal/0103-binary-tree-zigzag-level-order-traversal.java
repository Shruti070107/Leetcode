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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> list=new ArrayList<>();
        Queue<TreeNode> q= new LinkedList<>();
        if(root==null){
            return list;
        }

        q.add(root);
        int flag=0;
        while(!q.isEmpty()){
            int size =q.size();
            List<Integer> level=new ArrayList<>();

            for(int i=0;i<size;i++){
                TreeNode curr=q.poll();
                level.add(curr.val);  //addFirst or addLast if flag=1/0

                if(curr.left != null){
                    q.add(curr.left);
                }
                if(curr.right !=null){
                    q.add(curr.right);
                }
            }
            if(flag==1){
                Collections.reverse(level);
            }
            list.add(level);

            flag=(flag == 0)?1:0;
        }
        return list;
    }
}