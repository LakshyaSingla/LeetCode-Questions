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
        Map<TreeNode, TreeNode> mpp = new HashMap<>();
        markParents(root, mpp);

        List<Integer> ans = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();
        q.offer(target);
        visited.add(target);
        int count = 0;
        while(!q.isEmpty()){
            int size = q.size();
            if(count == k) break;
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
                TreeNode parent = mpp.get(node);
                if(parent != null && !visited.contains(parent)){
                    q.offer(parent);
                    visited.add(parent);
                }
            }
            count++;
        }
        while(!q.isEmpty()){
            ans.add(q.poll().val);
        }
        return ans;
    }

    void markParents(TreeNode root, Map<TreeNode, TreeNode> mpp){
        if(root == null) return;
        Queue<TreeNode> q=  new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int size = q.size();

            for(int i = 0; i < size; i++){
                TreeNode temp = q.poll();
                if(temp.left != null){
                    q.offer(temp.left);
                    mpp.put(temp.left, temp);
                }
                if(temp.right != null){
                    q.offer(temp.right);
                    mpp.put(temp.right, temp);
                }
            }
        }
    }
}