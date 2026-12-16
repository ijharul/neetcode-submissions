class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n=intervals.length;
        if(n==0) return 0;
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
    
        int i=0;
        int j=1;
        int count=0;
        while(j<n){
            if(intervals[i][1]<=intervals[j][0]){
                i=j;
                j++;
            }else{
                count++;
               if(intervals[i][1]>intervals[j][1]){
                i=j;
               }
               j++;
            }
        }
        return count;
    }
}
