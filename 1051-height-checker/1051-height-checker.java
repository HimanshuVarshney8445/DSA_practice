class Solution {
    public int heightChecker(int[] heights) {
        int count=0;
        int[] temp = heights.clone();
        Arrays.sort(heights);
        for(int i=0;i<heights.length;i++){
            if(heights[i]!=temp[i]) count++;
        }
        return count;
    }
}