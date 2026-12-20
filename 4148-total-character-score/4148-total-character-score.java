class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int count=0;
        HashMap<Character,Integer> map = new HashMap<>();
        for(char ch:word.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<chars.length();i++){
            char ch = chars.charAt(i);
            if(map.containsKey(ch)){
                int num = limits[i];
                if(map.get(ch)>=num) count+=num;
                else count+=map.get(ch);
            }
        }
        return count;
    }
}