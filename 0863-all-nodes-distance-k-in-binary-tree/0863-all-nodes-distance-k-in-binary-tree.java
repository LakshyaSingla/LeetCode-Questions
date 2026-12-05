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
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        markParent(root, parent);

        Queue<TreeNode> q = new LinkedList<>();
        List<Integer> ans = new ArrayList<>();
        Set<TreeNode> visited = new HashSet<>();

        q.offer(target);
        visited.add(target);
        int distance = 0;
        while(!q.isEmpty()){
            int size = q.size();
            if(distance == k) break;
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
                TreeNode p1 = parent.get(node);
                if(p1 != null && !visited.contains(p1)){
                    q.offer(p1);
                    visited.add(p1);
                }
            }
            distance++;
        }
        while(!q.isEmpty()){
            ans.add(q.poll().val);
        }
        return ans;
    }

    void markParent(TreeNode root, Map<TreeNode, TreeNode> parent){
        Queue<TreeNode> q = new LinkedList<>();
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