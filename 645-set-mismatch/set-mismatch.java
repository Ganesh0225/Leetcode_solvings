class Solution {
    public int[] findErrorNums(int[] nums) {
        // int rep=0,sum=0;
        // int n=nums.length;
        // boolean[] visit=new boolean[n+1];
        // for(int num:nums){
        //     if(visit[num]) rep=num;
        //     visit[num]=true;
        //     sum+=num;
        // }
        // sum-=rep;
        // int actual=(n*(n+1))/2;
        // int miss=Math.abs(actual-sum);
        // return new int[]{rep,miss};
        int n=nums.length;
        int[] freq=new int[n+1];
        for(int i=0;i<n;i++){
            freq[nums[i]]++;
        }
        int rep=0,miss=0;
        for(int i=1;i<freq.length;i++){
            if(freq[i]==2) rep=i;
            if(freq[i]==0) miss=i;
        }
        return new int[]{rep,miss};
    }
}