class Solution {
    long ans = 0;
    public int reversePairs(int[] nums) {
        int n = nums.length;
        int low = 0;

        mergeSort(nums, low, n-1);
        return (int)ans;
    }

    private void mergeSort(int[] nums, int low, int high){
        if(low >= high) return;

        int mid = (low + high)/2;

        mergeSort(nums, low, mid);
        mergeSort(nums, mid+1, high);
        countPairs(nums, low, high, mid);
        merge(nums, low, high, mid);
    }

    private void countPairs(int[] nums, int low, int high, int mid){
        int j =  mid+1;

        for(int i = low; i<=mid; i++){
            while(j <= high && nums[i] > (long) 2*nums[j]){
                j++;
            }

            ans += j - (mid+1);
        }
    }

    private void merge(int[] nums, int low, int high, int mid){
        int[] temp = new int[high - low + 1];
        int n = mid;
        int m = high;
        int i = low, j = mid+1, k = 0;

        while(i <= n && j <= m){
            if(nums[i] <= nums[j]){
                temp[k] = nums[i];
                i++;
            }else{
                temp[k] = nums[j];
                j++;
            }
            k++;
        }

        while(i <= n){
            temp[k] = nums[i];
            i++;
            k++;
        }

        while(j <= m){
            temp[k] = nums[j];
            j++;
            k++;
        }
        k = 0;
        for(int s=low; s<=high; s++){
            nums[s] = temp[k];
            k++;
        }
    }
}