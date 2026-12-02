class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;

        //if(n == 0) return 0;
        if(n == 1) return heights[0];

        int[] next = new int[n];
        Arrays.fill(next, n);

        int[] prev = new int[n];
        Arrays.fill(prev, -1);
        
        Stack<Integer> stack = new Stack<>();
        stack.push(0);

        for(int i=1; i<n; i++){
            while(!stack.isEmpty() && heights[i]<heights[stack.peek()]){
                int popped = stack.pop();
                next[popped] = i;
            }
            stack.push(i);
        }

        stack.clear();
        stack.push(n-1);

        for(int i=n-2; i>=0; i--){
            while(!stack.isEmpty() && heights[i]<heights[stack.peek()]){
                int popped = stack.pop();
                prev[popped] = i;
            }
            stack.push(i);
        }
        stack.clear();

        int ans = Integer.MIN_VALUE;

        for(int i=0; i<n; i++){
            ans = Math.max(ans, heights[i]*((next[i]-prev[i])-1));
        }

        return ans;
    }
}