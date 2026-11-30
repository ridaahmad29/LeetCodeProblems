class Pair{
    int row;
    int col;

    Pair(int row, int col) {
        this.row = row;
        this.col = col;
    }
}
class Solution {
    public int[][] highestPeak(int[][] mat) {
        Queue<Pair> q = new LinkedList<>();
        int m = mat.length;
        int n = mat[0].length;
        int[][] ans = new int[m][n];
        for(int i = 0; i< m;i++){
            for(int j = 0 ;j< n;j++){
                if(mat[i][j]==1){
                    q.add(new Pair(i,j));
                }
            }
        }
        while(!q.isEmpty()){
            Pair t = q.poll();
            int r =t.row;
            int c= t.col;

            if(r+1 < m && mat[r+1][c]==0 && ans[r+1][c]==0 ){
                q.add(new Pair(r+1, c));
                ans[r+1][c]=ans[r][c]+1;
            }
            if(r-1 >= 0 && mat[r-1][c]==0 && ans[r-1][c]==0){
                q.add(new Pair(r-1, c));
                ans[r-1][c]=ans[r][c]+1;
            }
            if(c+1 < n && mat[r][c+1]==0 && ans[r][c+1]==0){
                q.add(new Pair(r, c+1));
                ans[r][c+1]=ans[r][c]+1;
            }
            if(c-1 >= 0 && mat[r][c-1]==0 && ans[r][c-1]==0){
                q.add(new Pair(r, c-1));
                ans[r][c-1]=ans[r][c]+1;
            }
        }
        return ans;
    }
}