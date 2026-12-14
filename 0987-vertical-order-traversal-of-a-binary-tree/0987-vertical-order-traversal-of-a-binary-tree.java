
import java.util.*;

class Solution {

    public List<List<Integer>> verticalTraversal(TreeNode root) {

        // Stores column -> row -> node values
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map
            = new TreeMap<>();

        // BFS queue stores: node, row, column
        Queue<Object[]> queue = new LinkedList<>();

        queue.offer(new Object[]{root, 0, 0});

        while (!queue.isEmpty()) {

            Object[] curr = queue.poll();

            TreeNode node = (TreeNode) curr[0];
            int row = (int) curr[1];
            int col = (int) curr[2];

            // Create column if it doesn't exist
            map.putIfAbsent(col, new TreeMap<>());

            // Create row if it doesn't exist
            map.get(col).putIfAbsent(row, new PriorityQueue<>());

            // Add node value
            map.get(col).get(row).offer(node.val);

            // Process left child
            if (node.left != null) {
                queue.offer(new Object[]{
                    node.left, row + 1, col - 1
                });
            }

            // Process right child
            if (node.right != null) {
                queue.offer(new Object[]{
                    node.right, row + 1, col + 1
                });
            }
        }

        // Build final answer
        List<List<Integer>> result = new ArrayList<>();

        for (TreeMap<Integer, PriorityQueue<Integer>> rows : map.values()) {

            List<Integer> columnList = new ArrayList<>();

            for (PriorityQueue<Integer> values : rows.values()) {

                while (!values.isEmpty()) {
                    columnList.add(values.poll());
                }
            }

            result.add(columnList);
        }

        return result;
    }
}
