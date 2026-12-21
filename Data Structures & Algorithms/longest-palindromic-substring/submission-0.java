class Solution {

   public int expand(String s , int left , int right){
      while(left >=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
        left--;
        right++;
      }

      return right-left-1;
   }

    public String longestPalindrome(String s) {
  
        int start=0;
        int end=0;
        for(int i=0; i<s.length(); i++){
             int ls= expand(s,i,i);
             int rs= expand(s,i,i+1);
             int maxlen=Math.max(ls,rs);

             if(maxlen > (end - start)){
                start= i-(maxlen-1)/2;
                end= i+ maxlen/2;
             }
             
        }

        return s.substring(start,end+1);
    }
}
