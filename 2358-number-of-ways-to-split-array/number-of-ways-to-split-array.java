class Solution {
    public int waysToSplitArray(int[] nums) {
        long sum=0;
        for(int val:nums) sum+=val;
        long left=0;
        int count=0,n=nums.length;
        for(int i=0;i<n-1;i++){
            left+=nums[i];
            long right=sum-left;
            if(left>=right) count++;
        }
        return count;
    }

}