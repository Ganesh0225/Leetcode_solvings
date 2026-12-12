class Solution {
    public int firstUniqChar(String s) {
        //return s.indexOf(char);
        // Map<Character,Integer> map=new HashMap<>();
        // for(char ch:s.toCharArray()){
        //     map.put(ch,map.getOrDefault(ch,0)+1);
        // }
        // for(char ch:s.toCharArray()){
        //     if(map.get(ch)==1) return s.indexOf(ch);
        // }
        // return -1;

        int[] arr = new int[26];
        for (int i = 0; i < s.length(); i++) {
            arr[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (arr[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }
}