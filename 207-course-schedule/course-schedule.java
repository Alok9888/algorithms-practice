class Solution {
    boolean ans = true;
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        int [] vis = new int[numCourses];
        for(int i=0; i<numCourses; i++) adj.add(new ArrayList<>());
        for(int[] sub : prerequisites){
            adj.get(sub[0]).add(sub[1]);
        }
        for(int i=0; i<numCourses; i++){
            if(vis[i] == 0) dfs(i, vis, adj);
        }
        return ans;
    }

    public void dfs(int node, int[] vis, List<List<Integer>> adj){
        vis[node] = 1;
        for(int i : adj.get(node)){
            if(vis[i] == 0){
                dfs(i, vis, adj);
            }else if(vis[i] == 1){
                ans = false;
            }
        }
        vis[node] = 2;
    }
}