class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> m = new HashMap<>();

        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            m.put(c,m.getOrDefault(c,0)+1);
        }

        for(int j=0; j<t.length(); j++){
            char ch = t.charAt(j);
            m.put(ch,m.getOrDefault(ch,0)-1);
        }

        for(int val : m.values()){
            if(val!=0){
                return false;
            }
        }

        return true;
    }
}
