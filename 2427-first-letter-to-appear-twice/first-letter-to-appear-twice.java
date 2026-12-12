class Solution {
    public char repeatedCharacter(String s) {
        Set<Character> set=new HashSet<>();
        char res=' ';
        for(char ch:s.toCharArray()){
            if(set.contains(ch)){
                res=ch;
                break;
            }
            set.add(ch);
        }
        return res;
    }
}