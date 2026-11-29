class Solution {
    private static class UnionFind {
        private final int[] parent;
        private final int[] size;

        UnionFind(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) {
                return;
            }
            if (size[rootA] < size[rootB]) {
                int temp = rootA;
                rootA = rootB;
                rootB = temp;
            }
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        UnionFind uf = new UnionFind(n);
        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int pu = uf.find(requests[i][0]);
            int pv = uf.find(requests[i][1]);

            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean blocked = false;
            for (int[] res : restrictions) {
                int px = uf.find(res[0]);
                int py = uf.find(res[1]);

                if ((px == pu && py == pv) || (px == pv && py == pu)) {
                    blocked = true;
                    break;
                }
            }

            if (blocked) {
                result[i] = false;
            } else {
                uf.union(pu, pv);
                result[i] = true;
            }
        }

        return result;
    }
}
