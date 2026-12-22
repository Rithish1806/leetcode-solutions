class pair{
    int first;
    int second;

    public pair(int first,int second){
        this.first = first;
        this.second = second;
    }
}
class Solution {
    public void bfs(int r,int c,int[][] vis,char[][] grid){
        vis[r][c] = 1;
        Queue<pair> q = new LinkedList<pair>();
        q.add(new pair(r,c));

        int m = grid.length;
        int n = grid[0].length;

        while(!q.isEmpty()){
            int row = q.peek().first;
            int col = q.peek().second;
            q.poll();

            int[] delrow = {-1,0,1,0};
            int[] delcol = {0,1,0,-1};

            for(int i=0;i<4;i++){
                int nrow = row + delrow[i];
                int ncol = col + delcol[i];
                if(nrow>=0 && nrow<m && ncol>=0 && ncol<n && vis[nrow][ncol] == 0
                && grid[nrow][ncol] == '1'){
                    vis[nrow][ncol] = 1;
                    q.add(new pair(nrow,ncol));
                }
            }
        }
    }
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] vis = new int[m][n];
        int count = 0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(vis[i][j] == 0 && grid[i][j] == '1'){
                    count++;
                    bfs(i,j,vis,grid);
                }
            }
        }
        return count;
    }
}