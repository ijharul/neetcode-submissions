class Solution {
    public boolean hasDuplicate(int[] nums) {
        int size = nums.length;

        HashSet<Integer> s = new HashSet<>();

        for(int i=0; i<size; i++){
            if(s.contains(nums[i])){
                return true;
            }
            s.add(nums[i]);
        }

        return false;
    }
}