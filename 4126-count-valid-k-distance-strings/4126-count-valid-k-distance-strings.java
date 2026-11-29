class Solution {
    public int power(int n, int k) {
        int MOD = 1_000_000_007;
        long ans = 1;
        while(k>0){
            if(k%2 == 1){
                ans = (ans*n) % MOD;
        }
        n = (int)(((long)n * n) % MOD);
        k /= 2;
    }
    return (int)ans;
}
    public int countValidStrings(int n, int k) {
        int MOD = 1_000_000_007;
        long n1 = power(26,k);
        long n2 = power(25,n-k);
        return (int)((n1*n2)%MOD);
    }
}