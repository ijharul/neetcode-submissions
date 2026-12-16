/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        int size = intervals.size();
        
        Collections.sort(intervals,(a,b)->Integer.compare(a.start,b.end));
        
        for(int i=0; i<size-1; i++){
            if(intervals.get(i).end > intervals.get(i+1).start){
                return false;
            }
        }

        return true;
    }
}
