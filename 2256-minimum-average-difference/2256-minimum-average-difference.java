class Solution {
    public int minimumAverageDifference(int[] nums) {
        int ans=0;
        long sum=0,left=0,temp = Long.MAX_VALUE;
        for(int i:nums) sum+=i;
        for(int i=0;i<nums.length;i++){
            left+=nums[i];
            long diff = Math.abs((left/(i+1))-(sum-left)/Math.max(nums.length-i-1,1));
            if(diff<temp){
                temp=diff;
                ans=i;
            }
        }
        return ans;
    }
}