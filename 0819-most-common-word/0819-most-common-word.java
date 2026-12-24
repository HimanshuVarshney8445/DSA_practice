class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        int max=0;
        String sp="";
        paragraph=paragraph.replaceAll("[^a-zA-z ]"," ");
        String[] str = paragraph.split("\\s+");
        HashMap<String,Integer> map = new HashMap<>();
        for(int i=0;i<str.length;i++){
            String temp = str[i].toLowerCase();
            map.put(temp,map.getOrDefault(temp,0)+1);
        }
        HashSet<String> set = new HashSet<>();
        for(String s:banned){
            set.add(s);
        }
        for(Map.Entry<String,Integer> temp : map.entrySet()){
            String s1 = temp.getKey();
            int n1 = temp.getValue();
            if(set.contains(s1)) continue;
            else{
                if(n1>max){
                    max=n1;
                    sp=s1;
                }
            }
        }
        return sp;
    }
}