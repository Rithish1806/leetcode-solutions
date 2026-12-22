class Solution {
    public void dfs(int node,ArrayList<ArrayList<Integer>> adj,int[] vis){
        vis[node] = 1;
        for(int i:adj.get(node)){
            if(vis[i]==0){
                dfs(i,adj,vis);
            }
        }
    }
    public int findCircleNum(int[][] matrix) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<matrix.length;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]==1 && i != j){
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }

        int[] vis = new int[adj.size()];
        int count = 0;
        for(int i=0;i<vis.length;i++){
            if(vis[i]==0){
                count++;
                dfs(i,adj,vis);
            }
        }
        return count;
    }
}