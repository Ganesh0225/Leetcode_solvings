class Solution {
    public int minOperations(String s) {
        int moves=0;
        for(char ch:s.toCharArray()){
            if(ch=='a') continue;
            int val=ch-'a';
            moves=Math.max(moves,26-val);
        }
        return moves==26?0:moves;
    }
}