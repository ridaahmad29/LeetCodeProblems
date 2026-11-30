class Pair {
    int row;
    int col;

    Pair(int row, int col) {
        this.row = row;
        this.col = col;
    }
}

class Solution {
    public int[][] updateMatrix(int[][] mat) {
        Queue<Pair> q = new LinkedList<>();
        int m = mat.length;
        int n = mat[0].length;
        int[][] ans = new int[m][n];
        boolean[][] visit = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 0) {
                    q.add(new Pair(i, j));
                    visit[i][j] = true;
                }
            }
        }
        while (!q.isEmpty()) {
            Pair t = q.poll();
            int r = t.row;
            int c = t.col;

            if (r + 1 < m && !visit[r + 1][c]) {
                q.add(new Pair(r + 1, c));
                ans[r + 1][c] = ans[r][c] + 1;
                visit[r + 1][c] = true;
            }
            if (r - 1 >= 0 && !visit[r - 1][c]) {
                q.add(new Pair(r - 1, c));
                ans[r - 1][c] = ans[r][c] + 1;
                visit[r - 1][c] = true;
            }
            if (c + 1 < n && !visit[r][c + 1]) {
                q.add(new Pair(r, c + 1));
                ans[r][c + 1] = ans[r][c] + 1;
                visit[r][c + 1] = true;
            }
            if (c - 1 >= 0 && !visit[r][c - 1]) {
                q.add(new Pair(r, c - 1));
                ans[r][c - 1] = ans[r][c] + 1;
                visit[r][c - 1] = true;
            }
        }
        return ans;
    }
}