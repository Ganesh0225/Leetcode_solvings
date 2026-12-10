class Solution {
    public int smallestRangeI(int[] nums, int k) {
        int min=Integer.MAX_VALUE,max=Integer.MIN_VALUE;
        for(int val:nums){
            min=Math.min(min,val);
            max=Math.max(max,val);
        }
        return Math.max(0, (max - k) - (min + k));

        //int avg=(max+min)/2;
        // int mindif=Math.abs(min-avg);
        // if(mindif<=k){
        //     if(min<avg) min+=mindif;
        //     else min-=mindif;
        // }else{
        //     if(min<avg) min+=k;
        //     else min-=k;
        // }
        // int maxdif=Math.abs(max-avg);
        // if(maxdif<=k){
        //     if(max<avg) max+=maxdif;
        //     else max-=maxdif;
        // }else{
        //     if(max<avg) max+=k;
        //     else max-=k;
        // }
        // return max-min;
    }
}