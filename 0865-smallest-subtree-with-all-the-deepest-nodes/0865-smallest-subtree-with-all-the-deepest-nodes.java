
class Solution {

    public TreeNode subtreeWithAllDeepest(TreeNode root) {

        return dfs(root).node;
    }

    public Result dfs(TreeNode root) {

        // Base case
        if (root == null) {
            return new Result(0, null);
        }

        // Find left subtree depth
        Result left = dfs(root.left);

        // Find right subtree depth
        Result right = dfs(root.right);

        // If both depths are equal,
        // current node is the answer
        if (left.depth == right.depth) {
            return new Result(left.depth + 1, root);
        }

        // If left subtree is deeper
        if (left.depth > right.depth) {
            return new Result(left.depth + 1, left.node);
        }

        // If right subtree is deeper
        return new Result(right.depth + 1, right.node);
    }

    class Result {
        int depth;
        TreeNode node;

        Result(int depth, TreeNode node) {
            this.depth = depth;
            this.node = node;
        }
    }
}
