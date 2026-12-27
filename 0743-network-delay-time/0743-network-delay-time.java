class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] time : times) {
            int u = time[0];
            int v = time[1];
            int wt = time[2];
            adj.get(u).add(new int[] { v, wt });
        }
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.add(new int[] { k, 0 });
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int node = curr[0];
            int distance = curr[1];
            if (distance > dist[node])
                continue;
            for (int[] ngr : adj.get(node)) {
                int adjNgr = ngr[0];
                int wt = ngr[1];
                if (distance + wt < dist[adjNgr]) {
                    dist[adjNgr] = distance + wt;
                    pq.add(new int[] { adjNgr, dist[adjNgr] });
                }
            }
        }
        int ans = -1;
        for (int i = 1; i <=n; i++) {
            if (dist[i] == Integer.MAX_VALUE)
                return -1;
            ans = Math.max(dist[i], ans);
        }
        return ans;
    }
}