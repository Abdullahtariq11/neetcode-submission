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

    int preorderIndex = 0;
    HashMap<Integer, Integer> map = new HashMap<>();
    int[] preorder;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
         this.preorder = preorder;

        // Build hashmap for inorder indices
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        return dfs(0, inorder.length - 1);
    }

    public TreeNode dfs(int left, int right){

        if (left > right) {
            return null;
        }

        TreeNode root = new TreeNode(preorder[preorderIndex]);
        preorderIndex++;

        int mid = map.get(root.val);

        root.left = dfs(left, mid - 1);
        root.right = dfs(mid + 1, right);

        return root;
    }
}
