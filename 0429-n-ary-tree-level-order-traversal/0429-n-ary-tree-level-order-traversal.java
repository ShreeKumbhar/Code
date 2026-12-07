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
    public List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> res = new ArrayList<>();
        Queue<Node> q = new ArrayDeque<>();
        
        if(root==null){
            return res;
        }

        q.offer(root);

        while(!q.isEmpty()){

            int level = q.size();
            List<Integer> temp = new ArrayList<>();

            while(level-- > 0){

                Node node = q.poll();
                temp.add(node.val);

                for(Node child : node.children){
                    q.offer(child);
                }
            }
            res.add(temp);
        }

        return res;
    }
}