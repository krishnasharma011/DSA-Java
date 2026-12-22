class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        List<List<Integer>> li = new ArrayList<>();
        int i = 0;
        while(i < n && intervals[i][1] < newInterval[0]) {
            List<Integer> l = new ArrayList<>();
            l.add(intervals[i][0]);
            l.add(intervals[i][1]);
            li.add(l);
            i++;
        }
        int t = i;
        while(i < n && intervals[i][0] <= newInterval[1]) {
            i++;
        }
        List<Integer> l = new ArrayList<>();
        l.add(Math.min(intervals[t][0],newInterval[0]));
        l.add(Math.max(intervals[i - 1][1],newInterval[1]));
        li.add(l);
        while(i < n) {
            List<Integer> ll = new ArrayList<>();
            ll.add(intervals[i][0]);
            ll.add(intervals[i][1]);
            li.add(ll);
            i++;
        }
        int[][] ans = new int[li.size()][2];
        for(int j = 0; j < li.size(); j++) {
            ans[j][0] = li.get(j).get(0);
            ans[j][1] = li.get(j).get(1);
        }
        return ans;
    }
}