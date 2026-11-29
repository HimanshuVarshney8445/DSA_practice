class Solution {
    public int reverse(int num){
        int n=0;
        while(num>0){
            int d = num%10;
            n = n*10 + d;
            num/=10;
        }
        return n;
    }
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        for(int i:nums){
            int num = reverse(i);
            if(!set.contains(num)) return i;
        }
        return -1;
    }
}