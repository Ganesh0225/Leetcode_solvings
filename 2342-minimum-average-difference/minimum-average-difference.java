class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum=0;
        int n=nums.length;
        for(int val:nums) sum+=val;
        long min=Integer.MAX_VALUE,dif=0;
        int res=0;
        long cur=0;
        for(int i=0;i<n;i++){
            cur+=nums[i];
            long left=cur/(i+1);
            long right=0;
            if(i<n-1) right=(sum-cur)/(n-i-1);
            dif=Math.min(min,Math.abs(left-right));
            if(dif<min){
                min=dif;
                res=i;
            }
        }
        return res;
    }
}