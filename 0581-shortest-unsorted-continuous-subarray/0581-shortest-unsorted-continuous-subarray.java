class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int[] arr = Arrays.copyOf(nums,nums.length);
        Arrays.sort(arr);
        int start = 0;
        int end = nums.length-1;
        while(start<=end){
            if(arr[start]!=nums[start] && arr[end]!=nums[end]){
                return end - start + 1;
            }
            else if(arr[start]==nums[start] && arr[end]!=nums[end]){
                start++;
            }
            else if(arr[start]!=nums[start] && arr[end]==nums[end]){
                end--;
            }
            else{
                start++;
                end--;
            }
        }
        return 0;
    }
}