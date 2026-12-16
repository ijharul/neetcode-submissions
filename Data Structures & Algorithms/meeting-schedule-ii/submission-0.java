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
    public int minMeetingRooms(List<Interval> intervals) {
      TreeMap<Integer,Integer> event = new TreeMap<>();

      for(Interval interval : intervals){
        event.put(interval.start,event.getOrDefault(interval.start,0)+1);
        event.put(interval.end,event.getOrDefault(interval.end,0)-1);
      }

      int currMeetRoom=0;
      int maxMeetRoom=0;

      for(int delta : event.values()){
        currMeetRoom +=delta;
        maxMeetRoom=Math.max(maxMeetRoom,currMeetRoom);
      }

      return maxMeetRoom;
    }
}
