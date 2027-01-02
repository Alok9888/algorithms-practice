class Solution {
    public int singleNonDuplicate(int[] nums) {
        int left = 0;
        int n = nums.length;
        int right = n - 1;
        int mid = 0;

        while(left <= right){
            mid = left + (right - left)/2;
            if((mid<n-1 && mid>0) && nums[mid] != nums[mid+1] && nums[mid] != nums[mid-1]) return nums[mid];
            boolean first_of_pair = (mid<n-1 && nums[mid] == nums[mid+1]) ? true : false;

            if(first_of_pair){
                if(mid%2 == 0) left = mid + 1;
                else right = mid - 1;
            }else{
                if(mid%2 == 0) right = mid - 1;
                else left = mid + 1;
            }
        }

        return nums[mid];
    }
}