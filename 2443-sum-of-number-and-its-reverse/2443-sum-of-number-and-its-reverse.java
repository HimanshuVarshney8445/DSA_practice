class Solution {
    public int reverse(int n){
        int sum=0;
        while(n!=0){
            sum = sum*10 + (n%10);
            n/=10;
        }
        return sum;
    }
    public boolean sumOfNumberAndReverse(int num) {
        for(int i=0;i<=num;i++){
            if(i+reverse(i) == num) return true;
        }
        return false;
    }
}