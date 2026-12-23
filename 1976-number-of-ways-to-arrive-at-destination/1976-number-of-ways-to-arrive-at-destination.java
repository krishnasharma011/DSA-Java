class Solution {
    static final int MOD = 1_000_000_007;

    public int countPaths(int n, int[][] roads) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] road : roads) {
            int u = road[0];
            int v = road[1];
            int t = road[2];
            adj.get(u).add(new int[] { v, t });
            adj.get(v).add(new int[] { u, t });
        }
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        int[] ways = new int[n];
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));
        dist[0] = 0;
        ways[0] = 1;
        pq.offer(new long[] { 0, 0 });
        while (!pq.isEmpty()) {
            long[] curr = pq.poll();
            int node = (int) curr[0];
            long dst = curr[1];
            if (dst > dist[node])
                continue;
            for (int[] ngr : adj.get(node)) {
                int adjNode = ngr[0];
                int wt = ngr[1];
                long newDist = dst + wt;
                if (newDist < dist[adjNode]) {
                    dist[adjNode] = newDist;
                    ways[adjNode] = ways[node];
                    pq.offer(new long[] { adjNode, newDist });
                } else if (newDist == dist[adjNode]) {
                    ways[adjNode] = (ways[adjNode] + ways[node]) % MOD;
                }
            }
        }
        return ways[n - 1];
    }
}
