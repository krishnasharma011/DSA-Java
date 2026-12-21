class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int endTime = intervals[0][1];
        int ans = 1;
        for(int i = 1; i < n; i++) {
            if(intervals[i][0] >= endTime) {
                ans++;
                endTime = intervals[i][1];
            }
        }
        return n - ans;
    }
}