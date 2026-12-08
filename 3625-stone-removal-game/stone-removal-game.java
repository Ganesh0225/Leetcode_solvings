class Solution {
    public boolean canAliceWin(int n) {
        if(n<10) return false;
        int val=10;
        while(true){
            n-=val;
            if(val%2==0){
                if(n<val-1) return true;
            }else{
                if(n<val-1) return false;
            }
            val-=1;
        }
        
    }
}