
import java.util.*;

class Solution {

    HashMap<Integer, Integer> map = new HashMap<>();
    int postIndex;

    public TreeNode buildTree(int[] inorder, int[] postorder) {

        // Store inorder values and their indices
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        // Start from the last element of postorder
        postIndex = postorder.length - 1;

        return helper(inorder, postorder, 0, inorder.length - 1);
    }

    public TreeNode helper(int[] inorder, int[] postorder,
                           int left, int right) {

        // No elements available
        if (left > right) {
            return null;
        }

        // Create root using postorder
        int rootValue = postorder[postIndex--];
        TreeNode root = new TreeNode(rootValue);

        // Find root position in inorder
        int mid = map.get(rootValue);

        // Build RIGHT subtree first
        root.right = helper(inorder, postorder, mid + 1, right);

        // Build LEFT subtree
        root.left = helper(inorder, postorder, left, mid - 1);

        return root;
    }
}
