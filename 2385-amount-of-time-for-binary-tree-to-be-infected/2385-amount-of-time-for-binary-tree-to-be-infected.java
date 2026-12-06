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
     Map<TreeNode, TreeNode> mpp = new HashMap<>();
     TreeNode begin = markParent(root, start, mpp);   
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
            TreeNode parent = mpp.get(node);
            if(parent != null && !visited.contains(parent)){
                q.offer(parent);
                visited.add(parent);
                burnt = true;
            }
        }
        if(burnt) time++;
     }
     return time;
    }
    TreeNode markParent(TreeNode root, int start, Map<TreeNode, TreeNode> mpp){
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        TreeNode target = null;
        while(!q.isEmpty()){
            TreeNode node = q.poll();
            if(node.val == start) target = node;
            if(node.left != null){
                q.offer(node.left);
                mpp.put(node.left, node);
            }
            if(node.right != null){
                q.offer(node.right);
                mpp.put(node.right, node);
            }
        }
        return target;

        
    }
}