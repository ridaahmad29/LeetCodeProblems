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
class Pair {
    TreeNode node;
    int row;
    int col;

    Pair(TreeNode node, int row, int col) {
        this.node= node;
        this.row= row;
        this.col =col;
    }
}

class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        TreeMap<Integer ,TreeMap<Integer , PriorityQueue<Integer>>> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();
        List<List<Integer>> list = new ArrayList<>();

        q.add(new Pair(root,0,0));

        while(!q.isEmpty()){
            Pair top = q.poll();
            TreeNode node= top.node;
            int row = top.row;
            int col = top.col;
            
            map.putIfAbsent(col , new TreeMap<>());
            map.get(col).putIfAbsent(row ,new PriorityQueue<>());
            map.get(col).get(row).add(node.val);

            if(top.node.left!=null){
                q.add(new Pair(top.node.left , row+1 , col-1));
            }
            if(top.node.right!=null){
                q.add(new Pair(top.node.right , row+1 , col+1));
            }
        }
        for(TreeMap<Integer, PriorityQueue<Integer>> row : map.values()){
            List<Integer> l = new ArrayList<>();
            for(PriorityQueue<Integer> nodes : row.values()){
                while(!nodes.isEmpty()){
                    l.add(nodes.poll());
                }
            }
            list.add(l);
        }
        return list ; 
    }
}