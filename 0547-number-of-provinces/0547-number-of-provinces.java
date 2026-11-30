class Solution {
    public int findCircleNum(int[][] adj) {
        int n = adj.length;
        boolean[] visited = new boolean[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                bfs(i, adj, visited);
                count++;
            }
        }
        return count;
    }

    public void bfs(int i, int[][] adj, boolean[] visited) {
        int n = adj.length;
        Queue<Integer> q = new LinkedList<>();

        q.add(i);
        visited[i]=true;

        while(!q.isEmpty()){
            int front = q.remove();
            for(int j = 0; j< n;j++){
                if(visited[j]==false && adj[front][j]==1){
                    q.add(j); 
                    visited[j] = true;
                }
            }
        }
    }
}