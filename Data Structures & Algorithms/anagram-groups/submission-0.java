class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        HashMap<String,List<String>> m = new HashMap<>();

        for(int i=0; i<strs.length; i++){
            String s = strs[i];
            char [] arr = s.toCharArray();
            Arrays.sort(arr);
            String sorted = new String(arr);

            if(!m.containsKey(sorted)){
                m.put(sorted,new ArrayList<>());
            }
            m.get(sorted).add(s);
        }

        return new ArrayList<>(m.values());
    }
}
