class Solution {
    public int missingInteger(int[] nums) {
        //if(nums.length==1) return nums[0]+1;
        int sum=nums[0],n=nums.length;
        for(int i=1;i<n;i++){
            if(nums[i]-nums[i-1]==1){
                sum+=nums[i];
            }else break;
        }
        if(sum<nums[0]) return nums[0]+1;
        Set<Integer> set=new HashSet<>();
        for(int val:nums) set.add(val);
        int res=sum;
        while(set.contains(res)){
            res++;
        }
        return res;
    }
}