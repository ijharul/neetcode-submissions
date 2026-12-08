class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;

        if(n==0){
            return 0;
        }

        Arrays.sort(nums);
        int currCount=1;
        int maxCount=1;

        for(int i=0; i<n-1; i++){
            if(nums[i]==nums[i+1]){
                continue;
            }
            if(nums[i]+1==nums[i+1]){
                currCount++;
                maxCount=Math.max(maxCount,currCount);
            }else{
                currCount=1;
            }
        }
        
        return maxCount;
    }
}
