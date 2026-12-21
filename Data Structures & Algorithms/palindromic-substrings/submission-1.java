class Solution {
    public int expand(String s , int left , int right){
        int found=0;

        while(left>=0 && right<s.length() && s.charAt(left) == s.charAt(right)){
            found++;
            left--;
            right++;
        }

        return found;
    }

    public int countSubstrings(String s) {
        int count= 0;
        
        for(int i=0; i<s.length(); i++){
            count += expand(s,i,i); //odd
            count += expand(s,i,i+1); //even
        }

        return count;
    }
}
