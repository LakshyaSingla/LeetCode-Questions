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
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        markParent(root, target, k, parent);

        Queue<TreeNode> q = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();
        q.offer(target);
        visited.add(target);
        int dist = 0;
        while(!q.isEmpty()){
            int size = q.size();
            if(dist == k) break;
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
                TreeNode p = parent.get(node);
                if(p != null && !visited.contains(p)){
                    q.offer(p);
                    visited.add(p);
                }
            }
            dist++;
        }
        while(!q.isEmpty()){
            ans.add(q.poll().val);
        }
        return ans;

    }
    void markParent(TreeNode root, TreeNode target, int k, Map<TreeNode, TreeNode> parent){
        Queue<TreeNode> q = new LinkedList<>();
        if(root == null) return;
        q.offer(root);
        while(!q.isEmpty()){
            TreeNode node = q.poll();
            if(node.left != null){
                q.offer(node.left);
                parent.put(node.left, node);
            }
            if(node.right != null){
                q.offer(node.right);
                parent.put(node.right, node);
            }
        }
    }
}