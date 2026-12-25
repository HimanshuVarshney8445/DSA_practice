class Solution {
    public String decodeMessage(String key, String message) {
        char ch = 'a';
        HashMap<Character,Character> map = new HashMap<>();
        for(int i=0;i<key.length();i++){
            if(key.charAt(i)==' ' || map.containsKey(key.charAt(i))) continue;
            else map.put(key.charAt(i),ch++);
        }
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<message.length();i++){
            if(message.charAt(i)==' ') sb.append(' ');
            else sb.append(map.get(message.charAt(i)));
        }
        return sb.toString();
    }
}