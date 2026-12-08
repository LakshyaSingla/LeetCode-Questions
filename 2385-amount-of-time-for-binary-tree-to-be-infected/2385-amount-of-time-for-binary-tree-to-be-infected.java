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
    public int amountOfTime(TreeNode root, int start) {
        if(root == null) return 0;
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        TreeNode begin = markParent(root, start, parent);
        Queue<TreeNode> q = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();
        int time = 0;
        q.offer(begin);
        visited.add(begin);
        while(!q.isEmpty()){
            boolean burnt = false;
            int size = q.size();
            for(int i = 0; i < size; i++){
                TreeNode node = q.poll();
                if(node.left != null && !visited.contains(node.left)){
                    q.offer(node.left);
                    visited.add(node.left);
                    burnt = true;
                }
                if(node.right != null && !visited.contains(node.right)){
                    q.offer(node.right);
                    visited.add(node.right);
                    burnt = true;
                }
                TreeNode p = parent.get(node);
                if(p != null && !visited.contains(p)){
                    q.offer(p);
                    visited.add(p);
                    burnt = true;
                }
            }
            if(burnt) time++;
            
        }
        return time;
    }
    TreeNode markParent(TreeNode root, int start, Map<TreeNode, TreeNode> parent){
        TreeNode ans = null;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            TreeNode node = q.poll();
            if(node.val == start) ans = node;

            if(node.left != null){
                q.offer(node.left);
                parent.put(node.left, node);
            }
            if(node.right != null){
                q.offer(node.right);
                parent.put(node.right, node);
            }
        }
        return ans;
    }
}