class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> m = new HashMap<>();
        int left=0;
        int len=0;
        for(int right=0; right<s.length(); right++){
            if(m.containsKey(s.charAt(right))){
                left=Math.max(left,m.get(s.charAt(right))+1);
            }

            len=Math.max(len,right-left+1);
            m.put(s.charAt(right),right);
        }
        return len;
    }
}
