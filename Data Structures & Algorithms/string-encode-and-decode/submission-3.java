class Solution {

    public String encode(List<String> strs) {
        StringBuilder encodingString = new StringBuilder();

        for(String str : strs){
            encodingString.append(str.length()).append("#").append(str);
        }

        return encodingString.toString();
    }

    public List<String> decode(String str) {
        List<String> decodeString = new ArrayList<>();
         

         int i=0;

         while(i<str.length()){
            int j=i;

            while(str.charAt(j)!='#'){
                j++;
            }

            int len=Integer.parseInt(str.substring(i,j));

            int start = j + 1;
            int end=start +len;

            decodeString.add(str.substring(start,end));
            
            i=end;
            
         }

         return decodeString;
        
    }
}
