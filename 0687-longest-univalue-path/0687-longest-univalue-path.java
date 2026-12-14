
class Solution {

    int maxLength = 0;

    public int longestUnivaluePath(TreeNode root) {

        dfs(root);

        return maxLength;
    }

    public int dfs(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int left = dfs(root.left);
        int right = dfs(root.right);

        int leftPath = 0;
        int rightPath = 0;

        // Check if left child has same value
        if (root.left != null && root.left.val == root.val) {
            leftPath = left + 1;
        }

        // Check if right child has same value
        if (root.right != null && root.right.val == root.val) {
            rightPath = right + 1;
        }

        // Longest path passing through current node
        maxLength = Math.max(maxLength, leftPath + rightPath);

        // Return the longest single path to parent
        return Math.max(leftPath, rightPath);
    }
}
