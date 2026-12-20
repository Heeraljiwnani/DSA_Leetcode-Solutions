
import java.util.*;

class Solution {

    int n;
    int LOG;

    int[][] up;
    int[] depth;
    int[] tin, tout;
    int[] basePrefix;
    int[] parent;
    int[] subtreeSize;

    // Fenwick Tree for XOR range updates and point queries
    class Fenwick {

        int[] bit;
        int n;

        Fenwick(int n) {
            this.n = n;
            bit = new int[n + 2];
        }

        void update(int idx, int val) {

            while (idx <= n + 1) {
                bit[idx] ^= val;
                idx += idx & -idx;
            }
        }

        void rangeUpdate(int l, int r, int val) {

            update(l + 1, val);
            update(r + 2, val);
        }

        int query(int idx) {

            int result = 0;
            idx++;

            while (idx > 0) {
                result ^= bit[idx];
                idx -= idx & -idx;
            }

            return result;
        }
    }

    public List<Boolean> palindromePath(
        int n, int[][] edges, String s, String[] queries) {

        this.n = n;

        // 1. Build adjacency list
        List<Integer>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            graph[u].add(v);
            graph[v].add(u);
        }

        char[] chars = s.toCharArray();

        // 2. Initialize arrays
        parent = new int[n];
        depth = new int[n];
        tin = new int[n];
        tout = new int[n];
        basePrefix = new int[n];
        subtreeSize = new int[n];

        Arrays.fill(parent, -1);

        // 3. Iterative DFS / Euler Tour
        int[] stack = new int[n];
        int[] order = new int[n];

        int top = 0;
        int timer = 0;

        stack[top++] = 0;
        parent[0] = 0;

        basePrefix[0] = 1 << (chars[0] - 'a');

        while (top > 0) {

            int u = stack[--top];

            tin[u] = timer;
            order[timer++] = u;

            for (int v : graph[u]) {

                if (v == parent[u]) {
                    continue;
                }

                parent[v] = u;
                depth[v] = depth[u] + 1;

                basePrefix[v] =
                    basePrefix[u] ^ (1 << (chars[v] - 'a'));

                stack[top++] = v;
            }
        }

        // 4. Calculate subtree sizes
        Arrays.fill(subtreeSize, 1);

        for (int i = n - 1; i > 0; i--) {

            int u = order[i];

            subtreeSize[parent[u]] += subtreeSize[u];
        }

        for (int i = 0; i < n; i++) {
            tout[i] = tin[i] + subtreeSize[i] - 1;
        }

        // 5. Binary lifting table
        LOG = 1;

        while ((1 << LOG) <= n) {
            LOG++;
        }

        up = new int[LOG][n];

        for (int i = 0; i < n; i++) {
            up[0][i] = parent[i];
        }

        for (int j = 1; j < LOG; j++) {

            for (int i = 0; i < n; i++) {

                up[j][i] =
                    up[j - 1][up[j - 1][i]];
            }
        }

        // 6. Initialize Fenwick Tree
        Fenwick fenwick = new Fenwick(n);

        List<Boolean> result = new ArrayList<>();

        // 7. Process queries
        for (String q : queries) {

            String[] parts = q.split(" ");

            if (parts[0].equals("update")) {

                int u = Integer.parseInt(parts[1]);
                char newChar = parts[2].charAt(0);

                int oldMask = 1 << (chars[u] - 'a');
                int newMask = 1 << (newChar - 'a');

                int delta = oldMask ^ newMask;

                // Update the entire subtree
                fenwick.rangeUpdate(
                    tin[u], tout[u], delta
                );

                chars[u] = newChar;
            }

            else {

                int u = Integer.parseInt(parts[1]);
                int v = Integer.parseInt(parts[2]);

                // Current prefix XOR masks
                int pu = basePrefix[u] ^
                         fenwick.query(tin[u]);

                int pv = basePrefix[v] ^
                         fenwick.query(tin[v]);

                // Find Lowest Common Ancestor
                int lca = findLCA(u, v);

                int lcaMask =
                    1 << (chars[lca] - 'a');

                // Calculate path XOR mask
                int mask = pu ^ pv ^ lcaMask;

                // Check if at most one bit is set
                boolean possible =
                    (mask & (mask - 1)) == 0;

                result.add(possible);
            }
        }

        return result;
    }

    // 8. Lowest Common Ancestor
    private int findLCA(int u, int v) {

        if (depth[u] < depth[v]) {

            int temp = u;
            u = v;
            v = temp;
        }

        // Bring u to the same depth as v
        int diff = depth[u] - depth[v];

        for (int j = 0; j < LOG; j++) {

            if ((diff & (1 << j)) != 0) {
                u = up[j][u];
            }
        }

        if (u == v) {
            return u;
        }

        // Move both nodes upwards
        for (int j = LOG - 1; j >= 0; j--) {

            if (up[j][u] != up[j][v]) {

                u = up[j][u];
                v = up[j][v];
            }
        }

        return parent[u];
    }
}
