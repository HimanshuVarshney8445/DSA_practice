class Solution {
    public int findCenter(int[][] edges) {
        int[] temp = new int[edges.length+2];
        for(int[] arr:edges){
            temp[arr[0]]++;
            temp[arr[1]]++;
        }
        for(int i=0;i<temp.length;i++){
            if(temp[i]>1) return i;
        }
        return -1;
    }
}