class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<Integer> curr = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        dfs(nums, curr, ans, 0);
        return ans;
    }

    private void dfs(int[] nums, List<Integer> curr, List<List<Integer>> ans, int startIndex){
        ans.add(new ArrayList<>(curr));

        for(int i=startIndex; i<nums.length; i++){
            if(i>startIndex && nums[i] == nums[i-1]) continue;
            curr.add(nums[i]);
            dfs(nums, curr, ans, i+1);
            curr.remove(curr.size() - 1);
        }
    }
}