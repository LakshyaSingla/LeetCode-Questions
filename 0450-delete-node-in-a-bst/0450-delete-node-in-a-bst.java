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
    TreeNode connector(TreeNode node){
        if(node.left == null){
            return node.right;
        }else if(node.right == null){
            return node.left;
        }

        TreeNode left = node.left;
        TreeNode right = node.right;

        while(left.right != null){
            left=  left.right;
        }
        left.right = right;
        return node.left;
    }
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) return null;

        if(root.val == key){
            return connector(root);
        }

        TreeNode temp = root;
        while(temp != null){
            if(temp.val > key){
                if(temp.left != null && temp.left.val == key){
                    temp.left = connector(temp.left);
                    break;
                }else{
                    temp = temp.left;
                }
            }else{
                if(temp.right != null && temp.right.val == key){
                    temp.right = connector(temp.right);
                    break;
                }else{
                    temp = temp.right;
                }
            }
        }
        return root;
    }
}