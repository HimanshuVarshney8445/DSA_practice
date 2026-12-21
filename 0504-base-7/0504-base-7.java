class Solution {
    public String convertToBase7(int num) {
        if(num==0) return "0";
        int temp=num;
        StringBuilder sb = new StringBuilder();
        if(num<0) num*=-1;
        while(num!=0){
            sb.append(num%7);
            num/=7;
        }
        if(temp<0) sb.append("-");
        return sb.reverse().toString();
    }
}