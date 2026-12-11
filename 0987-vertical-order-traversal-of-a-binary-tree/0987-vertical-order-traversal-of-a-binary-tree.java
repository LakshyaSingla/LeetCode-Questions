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
    int y;
    Trio(TreeNode node, int x, int y){
        this.node = node;
        this.x = x;
        this.y = y;
    }
 }
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> yMap = new TreeMap<>();
        Queue<Trio> q = new LinkedList<>();
        q.offer(new Trio(root, 0, 0));
        List<List<Integer>> ans = new ArrayList<>();
        

        while(!q.isEmpty()){
            Trio trio = q.poll();
            TreeNode node = trio.node;
            int x = trio.x;
            int y = trio.y;

            if(!yMap.containsKey(x)){
                yMap.put(x, new TreeMap<>());
            }
            if(!yMap.get(x).containsKey(y)){
                yMap.get(x).put(y, new PriorityQueue<>());
            }
            yMap.get(x).get(y).offer(node.val);

            if(node.left != null) q.offer(new Trio(node.left, x - 1, y + 1));
            if(node.right != null) q.offer(new Trio(node.right, x + 1, y + 1));
        }

        for(TreeMap<Integer, PriorityQueue<Integer>> mpp : yMap.values()){

            List<Integer> column = new ArrayList<>();

            for(PriorityQueue<Integer> pq : mpp.values()){
                while(!pq.isEmpty()){
                    column.add(pq.poll());
                }
                
            }
            ans.add(column);
        }
        return ans;
    }
}