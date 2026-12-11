class Solution {
    public String minWindow(String s, String t) {
        int n = s.length();

        if(t.length()>n) return "";

        HashMap<Character,Integer> m = new HashMap<>();

        for(int k=0; k<t.length(); k++){
            m.put(t.charAt(k),m.getOrDefault(t.charAt(k),0)+1);
        }

        int i=0;
        int j=0;

        int requiredCount=t.length();

        int minWindowSize = Integer.MAX_VALUE;;
        int start_i = 0;

        while(j<s.length()){
            Character ch = s.charAt(j);
           
             if(m.containsKey(ch)){
                if( m.get(ch)>0){
                requiredCount--;
                }
                m.put(ch, m.get(ch) - 1);
             }

            while(requiredCount==0){
                int currWindowSize=j-i+1;
                if(currWindowSize<minWindowSize){
                    minWindowSize=currWindowSize;
                    start_i=i;
                }
                

                if(m.containsKey(s.charAt(i))){
                    m.put(s.charAt(i),m.get(s.charAt(i))+1);
                    if(m.get(s.charAt(i))>0){
                        requiredCount++;
                    }
                }

                i++;
            }

            j++;
        }

        return minWindowSize==Integer.MAX_VALUE ? "" : s.substring(start_i,start_i+minWindowSize);
    }
}
