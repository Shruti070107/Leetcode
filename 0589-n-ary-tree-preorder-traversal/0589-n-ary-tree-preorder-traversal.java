/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public List<Integer> preorder(Node root) {
        List<Integer> list=new ArrayList<>();
        traversal(root,list);
        return list;
    }
    public static void traversal(Node root,List<Integer> list){
        if(root==null){
            return;
        }
        list.add(root.val);
        List<Node> list2=root.children;
        int i=0;
        while(i<list2.size()){
            traversal(list2.get(i),list);
            i++;
        }
        
    }
}