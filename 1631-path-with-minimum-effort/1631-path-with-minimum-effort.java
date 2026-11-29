class Solution {
    public int minimumEffortPath(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;
        int[][] dist = new int[rows][cols];
        for(int[] arr : dist) {
            Arrays.fill(arr, Integer.MAX_VALUE);
        }
        dist[0][0] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((x,y) -> x[2] - y[2]);
        pq.add(new int[]{0,0,0});
        int[] dr = {-1,0,1,0};
        int[] dc = {0,-1,0,1};
        while(!pq.isEmpty()) {
            int[] temp = pq.poll();
            int r = temp[0];
            int c = temp[1];
            int d = temp[2];
            if (d > dist[r][c]) continue;
            if(r == rows - 1 && c == cols - 1) return d;
            for(int i = 0; i < 4; i++) {
                int newr = r + dr[i];
                int newc = c + dc[i];
                if (newr >= 0 && newr < rows && newc >= 0 && newc < cols) {
                    int effort = Math.abs(heights[r][c] - heights[newr][newc]);
                    int newEffort = Math.max(effort, d);
                    if(newEffort < dist[newr][newc]) {
                        dist[newr][newc] = newEffort;
                        pq.add(new int[]{newr, newc, newEffort});
                    }
                }
            }
        }
        return 0;
    }
}