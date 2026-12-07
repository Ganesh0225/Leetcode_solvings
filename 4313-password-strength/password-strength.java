class Solution {
    public int passwordStrength(String password) {
        Set<Character> lower=new HashSet<>();
        Set<Character> upper=new HashSet<>();
        Set<Character> digit=new HashSet<>();
        Set<Character> spl=new HashSet<>();
        for(char ch:password.toCharArray()){
            if(Character.isLowerCase(ch)) lower.add(ch);
            else if(Character.isUpperCase(ch)) upper.add(ch);
            else if(Character.isDigit(ch)) digit.add(ch);
            else spl.add(ch);
        }
        int ans=0;
        ans+=(lower.size());
        ans+=(upper.size()*2);
        ans+=(digit.size()*3);
        ans+=(spl.size()*5);
        return ans;
    }
}