class Triple {
    int r;
    int c;
    int time;

    Triple(int r, int c, int time) {
        this.r = r;
        this.c = c;
        this.time = time;
    }
}

class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        Queue<Triple> q = new LinkedList<>();
        for(int i = 0; i< m ;i++){
            for(int j = 0; j< n; j++){
                if(grid[i][j]==2){
                    q.add(new Triple(i,j,0));
                }
            }
        }

        int max = 0; 
        while(q.size()>0){
            Triple t = q.poll();
            int row = t.r;
            int col = t.c;
            int time = t.time;

            max=Math.max(max,time);

            if(row+1 < m && grid[row+1][col]==1){
                grid[row+1][col]=2;
                q.add(new Triple(row+1 , col , time+1));
            }
            if(row-1 >= 0 && grid[row-1][col]==1){
                grid[row-1][col]=2;
                q.add(new Triple(row-1 , col , time+1));
            }
            if(col+1 < n && grid[row][col+1]==1){
                grid[row][col+1]=2;
                q.add(new Triple(row , col+1 , time+1));
            }
            if(col-1 >=0  && grid[row][col-1]==1){
                grid[row][col-1]=2;
                q.add(new Triple(row , col-1 , time+1));
            }
        }

        for(int i = 0; i< m ;i++){
            for(int j = 0; j< n;j++){
                if(grid[i][j]==1){
                    return -1;
                }
            }
        }

        return max;
    }
}