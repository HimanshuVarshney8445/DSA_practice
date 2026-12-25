class Solution {
    public int[] frequencySort(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i:nums) map.put(i,map.getOrDefault(i,0)+1);
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[1]!=b[1] ? a[1]-b[1] : b[0]-a[0]);
        for(Map.Entry<Integer,Integer> temp : map.entrySet()){
            pq.offer(new int[]{temp.getKey(),temp.getValue()});
        }
        int a=0;
        int[] temp = new int[nums.length];
        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int n1=curr[0];
            int n2=curr[1];
            while(n2-->0){
                temp[a++]=n1;
            }
        }
        return temp;
    }
}