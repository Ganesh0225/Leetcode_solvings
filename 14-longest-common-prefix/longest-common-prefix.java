class Solution {
    public String longestCommonPrefix(String[] strs) {
        String prefix=strs[0];
        for(String s:strs){
            int i=prefix.length()-1;
            while(!s.startsWith(prefix)){
                prefix=prefix.substring(0,i--);
            }
        }
        return prefix;
    }
}