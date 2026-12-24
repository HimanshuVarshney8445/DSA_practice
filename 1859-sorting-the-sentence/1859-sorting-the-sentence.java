class Solution {
    public String sortSentence(String s) {
        String[] str = s.split("\\s+");
        StringBuilder sb = new StringBuilder();
        String[] temp = new String[str.length];
        for(int i=0;i<str.length;i++){
            int n = str[i].charAt(str[i].length()-1)-'0';
            temp[n-1]=str[i].substring(0,str[i].length()-1);
        }
        for(int i=0;i<str.length;i++){
            sb.append(temp[i]+" ");
        }
        sb.deleteCharAt(sb.length()-1);
        return sb.toString();
    }
}