package four_kyu.sum_of_intervals;

import java.util.Arrays;
import java.util.Comparator;

public class Interval {
    public static int sumIntervals(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return 0;
        }

        Arrays.sort(intervals, Comparator.comparing((int[] a) -> a[0]).thenComparing((int[] a) -> a[1]));

        int totalLength = 0;
        int currentStart = intervals[0][0];
        int currentEnd = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {
            int nextStart = intervals[i][0];
            int nextEnd = intervals[i][1];

            if (nextStart < currentEnd) {
                currentEnd = Math.max(currentEnd, nextEnd);
            } else {
                totalLength += currentEnd - currentStart;
                currentStart = nextStart;
                currentEnd = nextEnd;
            }
        }
        totalLength += currentEnd - currentStart;

        return totalLength;
    }
}
