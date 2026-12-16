class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> rez = new ArrayList<>();
        boolean inserted = false;

        for (int i = 0; i < intervals.length; i++) {

            int[] current = intervals[i];

            if (current[1] < newInterval[0]) {
                rez.add(current);

            } else if (current[0] > newInterval[1]) {

                if (!inserted) {
                    rez.add(newInterval);
                    inserted = true;
                }

                rez.add(current);

            } else {
                newInterval[0] = Math.min(current[0], newInterval[0]);
                newInterval[1] = Math.max(current[1], newInterval[1]);
            }
        }

        if (!inserted) {
            rez.add(newInterval);
        }

        return rez.toArray(new int[rez.size()][]);
    }
}