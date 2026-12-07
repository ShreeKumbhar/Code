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
        
        List<List<Integer>> res = new ArrayList<>();
        Queue<TreeNode> q = new ArrayDeque<>();
        
        if(root==null){
            return res;
        }

        q.offer(root);
        boolean leftToRight = true;

        while(!q.isEmpty()){

            int level = q.size();
            List<Integer> temp = new ArrayList<>();

            while(level-- > 0){
                TreeNode node = q.poll();
                temp.add(node.val);

                if(node.left!=null){
                    q.offer(node.left);
                }
                if(node.right!=null){
                    q.offer(node.right);
                }
            }
            if(!leftToRight){
                Collections.reverse(temp);
            }

            res.add(temp);
            leftToRight = !leftToRight;
        }

        return res;

    }
}