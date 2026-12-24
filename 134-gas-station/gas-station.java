class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int gsum=0,csum=0;
        for(int i=0;i<gas.length;i++){
            gsum+=gas[i];
            csum+=cost[i];
        }
        if(gsum<csum) return -1;
        int tank=0,start=0;
        for(int i=0;i<gas.length;i++){
            int dif=gas[i]-cost[i];
            tank+=dif;
            if(tank<0){
                tank=0;
                start=i+1;
            }
        }
        return start;
    }
}