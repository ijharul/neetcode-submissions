class Solution {
    public int longestConsecutive(int[] nums) {
      int n = nums.length;
      if(n==0) return 0;

      HashSet<Integer> s = new HashSet<>();

      for(int num : nums){
        s.add(num);
      }   

      int maxCount=0;

      for(int num : s){
        if(!s.contains(num-1)){
            int currCount=1;
            int currNum=num;
        
            while(s.contains(currNum+1)){
                currCount++;
                currNum++;
            }
            maxCount=Math.max(maxCount,currCount);
        }
      }
       
       return maxCount;

    }
}
