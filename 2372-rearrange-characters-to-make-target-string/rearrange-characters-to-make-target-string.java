class Solution {
    public int rearrangeCharacters(String s, String target) {
        Map<Character,Integer> tar=new HashMap<>();
        for(char ch:target.toCharArray()){
            tar.put(ch,tar.getOrDefault(ch,0)+1);
        }
        Map<Character,Integer> st=new HashMap<>();
        for(char ch:s.toCharArray()){
            st.put(ch,st.getOrDefault(ch,0)+1);
        }
        int min=Integer.MAX_VALUE;
        for(char ch:tar.keySet()){
            if(!st.containsKey(ch)) return 0;
            int val=st.get(ch)/tar.get(ch);
            min=Math.min(min,val);
        }
        return min;
    }
}