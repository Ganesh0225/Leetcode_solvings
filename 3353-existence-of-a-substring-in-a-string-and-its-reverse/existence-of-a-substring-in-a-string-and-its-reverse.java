class Solution {
    public boolean isSubstringPresent(String s) {
        for(int i=0;i<s.length()-1;i++){
            StringBuilder sub=new StringBuilder(s.substring(i,i+2));
            //sub=s.substring(i,i+1);
            if(s.contains(sub) && s.contains(sub.reverse())) return true;
        }
        return false;
    }
}