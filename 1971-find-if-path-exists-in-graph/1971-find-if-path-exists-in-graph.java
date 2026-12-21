class Solution {
    public boolean dfs(int node,int destination,ArrayList<ArrayList<Integer>> adj,int[] vis){
        if(node == destination)return true;
        vis[node] = 1;
        for(int i:adj.get(node)){
            if(vis[i]==0){
                if(dfs(i,destination,adj,vis))return true;
            }
        }
        return false;
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge:edges){
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] vis = new int[n];
        return dfs(source,destination,adj,vis);
    }
}