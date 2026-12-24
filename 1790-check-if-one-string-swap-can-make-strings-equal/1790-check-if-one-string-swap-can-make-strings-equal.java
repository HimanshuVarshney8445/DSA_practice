class Solution {
    public boolean areAlmostEqual(String s1, String s2) {
        int count=0;
        int[] t1 = new int[26];
        int[] t2 = new int[26];
        if(s1.length()!=s2.length()) return false;
        for(int i=0;i<s1.length();i++){
            if(s1.charAt(i)!=s2.charAt(i)) count++;
            t1[s1.charAt(i)-'a']++;
            t2[s2.charAt(i)-'a']++;
        }
        for(int i=0;i<26;i++){
            if(t1[i]!=t2[i]) return false;
        }
        return count==2 || count==0;
    }
}