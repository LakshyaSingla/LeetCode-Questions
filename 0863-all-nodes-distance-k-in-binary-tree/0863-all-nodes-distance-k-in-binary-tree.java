/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> ans = new ArrayList<>();
        Map<TreeNode, TreeNode> Parent = new HashMap<>();
        markParent(root, Parent);

        Queue<TreeNode> q = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();
        q.offer(target);
        visited.add(target);
        int dis = 0;
        while(!q.isEmpty()){
            int size = q.size();
            if(dis == k) break;
            
            for(int i = 0; i < size; i++){
                TreeNode node = q.poll();
            if(node.left != null && !visited.contains(node.left)){
                q.offer(node.left);
                visited.add(node.left);
            }
            if(node.right != null && !visited.contains(node.right)){
                q.offer(node.right);
                visited.add(node.right);
            }
            TreeNode p = Parent.get(node);
            if(p != null && !visited.contains(p)){
                q.offer(p);
                visited.add(p);
            }
            }
            dis++;
            
        }
        while(!q.isEmpty()){
            ans.add(q.poll().val);
        }
        return ans;

    }
    void markParent(TreeNode root, Map<TreeNode, TreeNode> Parent){
        if(root == null) return;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            TreeNode node = q.poll();
            
            if(node.left != null){
                q.offer(node.left);
                Parent.put(node.left, node);
            }
            if(node.right != null){
                q.offer(node.right);
                Parent.put(node.right, node);
            }
        }
    }
}