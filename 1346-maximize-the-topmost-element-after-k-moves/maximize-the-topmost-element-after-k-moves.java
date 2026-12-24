class Solution {
    public int maximumTop(int[] nums, int k) {
        int n=nums.length;
        // If there is only 1 element and k is odd, the pile will always be empty
        if(n==1  && k%2==1) return -1;
        int max=-1;
        // If there is only 1 element and k is odd, the pile will always be empty
        // then spend the last move putting the maximum removed element back
        for(int i=0;i<Math.min(n,k-1);i++){
            max=Math.max(max,nums[i]);
        }
        // Case 2: Remove exactly k elements, leaving nums[k] on top
        if(k<n){
            max=Math.max(max,nums[k]);
        }
        return max;
    }
}