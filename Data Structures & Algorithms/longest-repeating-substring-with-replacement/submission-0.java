class Solution {
    public int characterReplacement(String s, int k) {
        int  n = s.length();
        HashMap<Character, Integer> m = new HashMap<>();
        int maxFre=0;
        int left=0;
        int ans=0;
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            m.put(ch,m.getOrDefault(ch,0)+1);
            maxFre=Math.max(m.get(ch),maxFre);
            while((i-left+1)-maxFre>k){
             char lch=s.charAt(left);
             m.put(lch,m.get(lch)-1);
             left++;
            }
            ans=Math.max(ans,i-left+1);
        }
        return ans;
    }
}
