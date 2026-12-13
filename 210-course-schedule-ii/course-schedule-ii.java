class Solution {
    boolean check = true;
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] vis = new int[numCourses];
        int n = prerequisites.length;
        List<Integer> ans = new ArrayList<>();
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<numCourses; i++) adj.add(new ArrayList<>());

        for(int i=0; i<n; i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }

        for(int i=0; i<numCourses; i++){
            if(vis[i] == 0){
                dfs(i, vis, adj, ans);
            }
        }

        if(!check) return new int[] {};

        Collections.reverse(ans);
        int[] answer = new int[ans.size()];
        for(int i=0; i<ans.size(); i++){
            answer[i] = ans.get(i);
        }

        return answer;
    }

    private void dfs(int node, int[] vis, List<List<Integer>> adj, List<Integer> ans){
        vis[node] = 1;
        
        //bottom up
        for(int parent : adj.get(node)){
            if(vis[parent] == 0){
                dfs(parent, vis, adj, ans);
            }else if(vis[parent] == 1){
                check = false;
            }
        }
        ans.add(node);
        vis[node] = 2;
    }
}