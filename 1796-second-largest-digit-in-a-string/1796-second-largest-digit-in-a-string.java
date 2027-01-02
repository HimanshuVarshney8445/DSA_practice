class Solution {
    public int secondHighest(String s) {
        int one=-1,second=-1;
        for(char ch:s.toCharArray()){
            int num = ch-'0';
            if(num>=0 && num<=9){
                if(num > one){
                    second=one;
                    one=ch-'0';
                }else{
                    if(num<one && num>second) second=num;
                }
            }
        }
        return second;
    }
}