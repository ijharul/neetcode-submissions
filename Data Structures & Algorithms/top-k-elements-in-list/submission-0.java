class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> m = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            m.put(nums[i],m.getOrDefault(nums[i],0)+1);
        }

        List<Integer>[] bucket = new List[nums.length+1];

        for(int key : m.keySet()){
            int freq = m.get(key);
            if(bucket[freq]==null){
                bucket[freq]=new ArrayList<>();
            }
            bucket[freq].add(key);
        }
        int [] ans = new int[k];
        int j=0;
        for(int i=bucket.length-1; i>=1 && j<k; i--){
          if(bucket[i]!=null){
            for(int num : bucket[i]){
                ans[j++]=num;
                if(j==k){
                    break;
                }
            }
          }
        }

        return ans;
    }
}
