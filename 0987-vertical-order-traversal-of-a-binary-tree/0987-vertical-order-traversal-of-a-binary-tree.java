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

 class Trio{
    TreeNode node;
    int x;
    int level;
    Trio(TreeNode node, int x, int level){
        this.node = node;
        this.x = x;
        this.level = level;
    }
 }
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> yMap = new TreeMap<>();

        Queue<Trio> q = new LinkedList<>();
        q.offer(new Trio(root, 0, 0));
        while(!q.isEmpty()){
            int size = q.size();
            for(int i = 0; i < size; i++){
                Trio trio = q.poll();
                TreeNode node = trio.node;
                int x = trio.x;
                int level = trio.level;

                if(!yMap.containsKey(x)){
                    yMap.put(x, new TreeMap<>());
                }
                if(!yMap.get(x).containsKey(level)){
                    yMap.get(x).put(level, new PriorityQueue<>());
                }
                yMap.get(x).get(level).offer(node.val);

                if(node.left != null) q.offer(new Trio(node.left, x - 1, level + 1));
                if(node.right != null) q.offer(new Trio(node.right, x + 1, level + 1));
            }
        }

        List<List<Integer>> ans = new ArrayList<>();
        for(TreeMap<Integer, PriorityQueue<Integer>> mpp : yMap.values()){
            List<Integer> col = new ArrayList<>();
            for(PriorityQueue<Integer> pq : mpp.values()){
                while(!pq.isEmpty()){
                    col.add(pq.poll());
                }
            }
            ans.add(col);
        }
        return ans;

    }
}