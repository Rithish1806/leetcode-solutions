class Solution {
    public List<List<Integer>> queensAttacktheKing(int[][] q, int[] king) {
        int[][] board = new int[8][8];
        for(int[] x:q){
            board[x[0]][x[1]] = 1;
        }
        int[][] dir = {
            {-1,-1},{-1,0},{-1,1},{0,1},{1,1},{1,0},{1,-1},{0,-1}
        };
        List<List<Integer>> ans = new ArrayList<>();
        for(int[] d:dir){
            int r = king[0] + d[0];
            int c = king[1] + d[1];

            while(r>=0 && c>=0 && r<8 && c<8){
                if(board[r][c]==1){
                    ans.add(Arrays.asList(r,c));
                    break;
                }
                r+=d[0];
                c+=d[1];
            }
        }
        return ans;
    }
}