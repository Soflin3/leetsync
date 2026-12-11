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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        Queue<TreeNode> q = new  LinkedList<>();
        List<List<Integer>> lst = new LinkedList<>();
        if(root == null) return lst;
        q.offer(root);
        boolean flag = true;
    while(!q.isEmpty()){
        int size = q.size();
        List<Integer> lvl = new LinkedList<>();
        for(int i = 0 ; i < size ; i++){
            TreeNode node = q.poll();
        if(flag){
            lvl.addLast(node.val);
        }
        else{
            lvl.addFirst(node.val);
        }
        if(node.left != null){
            q.offer(node.left);
        }
        if(node.right != null){
            q.offer(node.right);
        }
        }
        lst.add(lvl);
        flag = !flag;
    }
    return lst;
    }
}