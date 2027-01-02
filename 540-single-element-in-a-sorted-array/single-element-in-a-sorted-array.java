class Solution {
    public int singleNonDuplicate(int[] nums) {
        int left = 0;
        int n = nums.length;
        int right = n - 1;
        int mid = 0;

        while (left <= right) {
            mid = left + (right - left) / 2;

            boolean isSingle = mid > 0 && mid < n - 1 && nums[mid] != nums[mid - 1] && nums[mid] != nums[mid + 1];

            if (isSingle) return nums[mid];

            boolean firstOfPair = mid < n - 1 && nums[mid] == nums[mid + 1];
            boolean evenIndex = mid % 2 == 0;

            if (firstOfPair) {
                if (evenIndex) left = mid + 1;   // before single
                else right = mid - 1;            // after single
            } else {
                if (evenIndex) right = mid - 1;  // after single
                else left = mid + 1;             // before single
            }
        }

        return nums[mid];
    }
}