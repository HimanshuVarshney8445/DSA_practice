class Solution {
    public boolean checkXMatrix(int[][] grid) {
        int n=grid.length;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if((i==j && grid[i][j]==0) || (i==(n-j-1) && grid[i][j]==0)) return false;
            }
        }
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(i==j || i==(n-j-1)) continue;
                if(grid[i][j]!=0) return false;
            }
        }
        return true;
    }
}