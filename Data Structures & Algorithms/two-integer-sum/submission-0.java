class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> m = new HashMap<Integer,Integer>();
        
        for(int i=0; i<nums.length; i++){
           int required=target-nums[i];
           if(m.containsKey(required)){
            return new int[]{m.get(required),i};
           }
           m.put(nums[i],i);
        }

        return new int[]{ };
    }
}
