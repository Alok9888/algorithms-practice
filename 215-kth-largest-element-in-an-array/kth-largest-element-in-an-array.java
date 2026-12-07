class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        int n = nums.length;
        for(int num : nums){
            minHeap.add(num);
        }

        for(int i=0; i<n-k; i++){
            minHeap.poll();
        }

        int ans = minHeap.peek(); 
        return ans;
    }
}