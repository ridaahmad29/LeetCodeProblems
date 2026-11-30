class Pair{
    int r; int c;
    Pair(int r, int c){
        this.r= r;
        this.c= c;
    }
}
class Solution {
    public int numEnclaves(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<Pair> q= new LinkedList<>();

        for(int i = 0; i< m ;i++){
            for(int j =0; j<n;j++){
                if(i==0 || j==0 || i == m-1 || j== n-1){
                    if(grid[i][j]==1){
                        grid[i][j]=-1;
                        q.add(new Pair(i,j));
                    }
                }
            }
        }
        while(q.size()>0){
            Pair p = q.poll();
            int row = p.r; int col = p.c;

            if(row+1 < m && grid[row+1][col]==1){
                grid[row+1][col]=-1;
                q.add(new Pair(row+1,col));
            }
            if(col+1 < n && grid[row][col+1]==1){
                grid[row][col+1]=-1;
                q.add(new Pair(row,col+1));
            }
            if(row-1 >=0 && grid[row-1][col]==1){
                grid[row-1][col]=-1;
                q.add(new Pair(row-1,col));
            }
            if(col-1 >=0 && grid[row][col-1]==1){
                grid[row][col-1]=-1;
                q.add(new Pair(row,col-1));
            }
            
        }

        int count = 0; 
        for(int i = 0;i < m;i++){
            for(int j = 0; j< n;j++){
                if(grid[i][j]==1){
                    count++;
                }
            }
        }
        return count;
    }
}