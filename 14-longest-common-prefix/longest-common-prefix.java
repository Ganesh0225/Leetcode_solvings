class Solution {
    public String longestCommonPrefix(String[] strs) {
        //cc lab lodhi ra metta
        String prefix=strs[0];
        for(String s:strs){
            int lastIndex=prefix.length()-1;
            while(!s.startsWith(prefix)){
                prefix=prefix.substring(0,lastIndex--);
            }
        }
        return prefix;
    }
}