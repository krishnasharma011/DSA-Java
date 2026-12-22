class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        if(n == 1) return intervals;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0],b[0]));
        List<List<Integer>> li = new ArrayList<>();
        int start = intervals[0][0];
        int end = intervals[0][1];
        int i = 1;
        while(i < n) {
            if(end >= intervals[i][0]){
                end = Math.max(end, intervals[i][1]);
            }
            else {
                List<Integer> l = new ArrayList<>();
                l.add(start);
                l.add(end);
                li.add(l);
                start = intervals[i][0];
                end = intervals[i][1];
            }
            i++;
        }
        List<Integer> l = new ArrayList<>();
        l.add(start);
        l.add(end);
        li.add(l);
        int[][] ans = new int[li.size()][2];
        for(int j = 0; j < li.size(); j++){
            ans[j][0] = li.get(j).get(0);
            ans[j][1] = li.get(j).get(1);
        }
        return ans;
    }
}
