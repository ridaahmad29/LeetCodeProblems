class Pair {
    int i;
    int j;

    Pair(int i, int j) {
        this.i = i;
        this.j = j;
    }
}
class Solution { 
    public int numIslands(char[][] grid) {                    // using bfs
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        int count = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char ch = grid[i][j];
                if (ch == '1' && !visited[i][j]) {
                    Queue<Pair> q = new LinkedList<>();
                    q.add(new Pair(i, j));
                    count++;
                    visited[i][j] = true;
                    while (!q.isEmpty()) {
                        Pair p = q.poll();
                        int r = p.i;
                        int c = p.j;

                        checkDirections(q,visited , grid, r, c, m , n);
                    }
                }
            }
        }

        return count;
    }

    public void checkDirections(Queue<Pair> q, boolean[][] visited,char[][] grid ,int r, int c, int m , int n ) {
        if (r + 1 < m && grid[r + 1][c] == '1' && !visited[r + 1][c]) { // down 
            q.add(new Pair(r + 1, c));
            visited[r + 1][c] = true;
        }
        if (c + 1 < n && grid[r][c + 1] == '1' && !visited[r][c + 1]) { // right
            q.add(new Pair(r, c + 1));
            visited[r][c + 1] = true;
        }
        if (r - 1 >=0 && grid[r - 1][c] == '1' && !visited[r - 1][c]) { // up 
            q.add(new Pair(r - 1, c));
            visited[r - 1][c] = true;
        }
        if (c - 1 >= 0 && grid[r][c - 1] == '1' && !visited[r][c - 1]) { // left
            q.add(new Pair(r, c - 1));
            visited[r][c - 1] = true;
        }
        return ;
    }
}