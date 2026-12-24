class Solution {
    public int findDuplicate(int[] nums) {
        Set<Integer>  set=new HashSet<>();
        int ans=0;
        for(int val:nums){
            if(set.contains(val)){
                ans=val;
                break;
            }
            set.add(val);
        }
        return ans;
    }
}