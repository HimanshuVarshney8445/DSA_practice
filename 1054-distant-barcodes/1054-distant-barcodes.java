class Solution {
    public int[] rearrangeBarcodes(int[] bar) {
        int[] temp = new int[10001];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> b[1]-a[1]);
        for(int i:bar) temp[i]++;
        for(int i=0;i<=10000;i++){
            if(temp[i]>0){
                pq.offer(new int[]{i,temp[i]});
            }
        }
        if(pq.size()==1) return bar;
        int i=0;
        int[] arr = new int[bar.length];
        while(i+1<bar.length && !pq.isEmpty()){
            int[] q1 = pq.poll();
            int[] q2 = pq.poll();
            arr[i++]=q1[0];
            arr[i++]=q2[0];
            if((q1[1]-1) > 0) pq.offer(new int[]{q1[0],q1[1]-1});
            if((q2[1]-1) > 0)pq.offer(new int[]{q2[0],q2[1]-1});
        }
        if(pq.size()>0) arr[i]=pq.poll()[0];
        return arr;
    }
}