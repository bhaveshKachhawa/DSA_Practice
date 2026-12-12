class Solution {
    public void sortColors(int[] nums) {
        int low = 0;
        int mid = 0;
        int high = nums.length-1;
        while(mid<=high)
        {
            if(nums[mid] == 0){
                swap(nums, low, mid);
                ++mid;
                ++low;
            }
            else if(nums[mid] == 1){
                ++mid;
            }
            else{
                swap(nums, mid, high);
                --high;
            }
        }
    }
            void swap(int[] nums, int index1, int index2){
            int temp = nums[index1];
            nums[index1] = nums[index2];
            nums[index2] = temp;
        }
}