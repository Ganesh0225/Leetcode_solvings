class Solution {
    public boolean areNumbersAscending(String s) {
        int val=0;
        for(String token:s.split(" ")){
            if(Character.isDigit(token.charAt(0))){
                int num=Integer.parseInt(token);
                if(val>=num) return false;
                val=num;
            }
        }
        return true;
    }
}