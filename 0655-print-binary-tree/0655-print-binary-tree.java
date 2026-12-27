
import java.util.*;

class Solution {

    public List<List<String>> printTree(TreeNode root) {

        // Calculate height
        int height = getHeight(root);

        // Calculate rows and columns
        int m = height + 1;
        int n = (int) Math.pow(2, height + 1) - 1;

        // Create matrix filled with empty strings
        List<List<String>> res = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            List<String> row = new ArrayList<>();

            for (int j = 0; j < n; j++) {
                row.add("");
            }

            res.add(row);
        }

        // Place nodes in the matrix
        fill(root, res, 0, 0, n - 1);

        return res;
    }

    // Find height of tree
    public int getHeight(TreeNode root) {

        if (root == null) {
            return -1;
        }

        return 1 + Math.max(
            getHeight(root.left),
            getHeight(root.right)
        );
    }

    // Recursively place nodes
    public void fill(TreeNode root, List<List<String>> res,
                     int row, int left, int right) {

        if (root == null) {
            return;
        }

        // Find middle column
        int mid = (left + right) / 2;

        // Place current node
        res.get(row).set(mid, String.valueOf(root.val));

        // Place left and right children
        fill(root.left, res, row + 1, left, mid - 1);

        fill(root.right, res, row + 1, mid + 1, right);
    }
}
