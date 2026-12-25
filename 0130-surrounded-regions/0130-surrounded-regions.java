class Solution {
    public void dfs(int r,int c,char[][] board){
        int m = board.length;
        int n = board[0].length;

        if(r<0 || c<0 || r>=m || c>=n || board[r][c]!='O')return ;

        board[r][c] = '#';

        dfs(r-1,c,board);//up
        dfs(r+1,c,board);//down
        dfs(r,c-1,board);//left
        dfs(r,c+1,board);//right
    }
    public void solve(char[][] board) {
        int r = board.length;
        int c = board[0].length;

        for(int i=0;i<c;i++){
            if(board[0][i]=='O'){
                dfs(0,i,board);
            }
            if(board[r-1][i]=='O'){
                dfs(r-1,i,board);
            }
        }
        for(int i=0;i<r;i++){
            if(board[i][0]=='O'){
                dfs(i,0,board);
            }
            if(board[i][c-1]=='O'){
                dfs(i,c-1,board);
            }
        }

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(board[i][j]=='#'){
                    board[i][j] = 'O';
                }
                else if(board[i][j]=='O'){
                    board[i][j] = 'X';
                }
            }
        }
    }
}