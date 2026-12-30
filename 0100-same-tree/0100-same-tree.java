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
   

public  List<Integer> storeElements(TreeNode root) {
    List<Integer> list = new ArrayList<>();

    if (root == null) {
    list.add(Integer.MAX_VALUE);
    return list;
    }

   
    list.add(root.val);

    list.addAll(storeElements(root.left));
    list.addAll(storeElements(root.right));

    return list;
}
    public boolean isSameTree(TreeNode p, TreeNode q) {
         List<Integer> tree1 = storeElements(p);
         List<Integer> tree2 = storeElements(q);

        boolean ans = tree1.equals(tree2);

        return ans;
    }
}