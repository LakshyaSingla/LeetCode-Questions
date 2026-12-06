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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if(root == null) return ans;
        func(root, ans, 0);
        return ans;
    }
    void func(TreeNode root, List<Integer> ans, int level){
        if(root == null) return;
        if(level == ans.size()){
            ans.add(root.val);
        }
        func(root.right, ans, level + 1);
        func(root.left, ans, level + 1);
    }
}