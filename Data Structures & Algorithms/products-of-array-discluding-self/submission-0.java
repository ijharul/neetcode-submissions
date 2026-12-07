class Solution {
    public int[] productExceptSelf(int[] nums) {
        int [] ans = new int[nums.length];
        int pre=1;
        int suff=1;
        for(int i=0; i<nums.length; i++){
           ans[i]=pre;
           pre*=nums[i];
        }

        for(int j=nums.length-1; j>=0; j--){
            ans[j]*=suff;
            suff*=nums[j];
        }

        return ans;
    }
}  
