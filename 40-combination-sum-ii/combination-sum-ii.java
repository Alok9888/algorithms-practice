class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        int n = candidates.length;
        List<Integer> curr = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        int sum = 0;
        int index = 0;
        Arrays.sort(candidates);
        backtrack(sum, target, index, curr, ans, candidates, n);
        return ans;
    }

    private void backtrack(int sum, int target, int index, List<Integer>curr, List<List<Integer>>ans, int[] nums, int n){
        if(sum > target){
            return;
        }
        if(sum == target){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i=index; i<n; i++){
            if(i>index && nums[i] == nums[i-1]) continue;
            curr.add(nums[i]);
            backtrack(sum + nums[i], target, i+1, curr, ans, nums, n);
            curr.remove(curr.size()-1);
        }
    }
}