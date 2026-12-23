class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        int[] outdegree = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < graph[i].length; j++) {
                int neighbor = graph[i][j];
                adj.get(neighbor).add(i);
                outdegree[i]++;
            }
        }        
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (outdegree[i] == 0) {
                q.add(i);
            }
        }
        List<Integer> ans = new ArrayList<>();
        while (!q.isEmpty()) {
            int node = q.poll();
            ans.add(node);
            for (int neighbor : adj.get(node)) {
                outdegree[neighbor]--;
                if (outdegree[neighbor] == 0) {
                    q.add(neighbor);
                }
            }
        }
        Collections.sort(ans);
        return ans;
    }
}