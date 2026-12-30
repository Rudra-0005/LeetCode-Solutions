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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        Queue<TreeNode> Q = new LinkedList<>();
        Q.add(q);
        Q.add(p);

        while(!Q.isEmpty()){
            TreeNode first = Q.poll();
            TreeNode second = Q.poll();

            if(first == null && second == null){
                continue;
            }
            else if( first == null || second == null ||first.val != second.val ){
                return false;
            }

            Q.add(first.left);
            Q.add(second.left);
            Q.add(first.right);
            Q.add(second.right);
        }
        return true;
    }
}