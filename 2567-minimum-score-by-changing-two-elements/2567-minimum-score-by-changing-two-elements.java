class Solution {
    public int minimizeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        if(n<=3)return 0;
        int left = 0;
        int right = n-3;
        int sum = Integer.MAX_VALUE;
        while(left<=2){
            int diff = nums[right] - nums[left];
            sum = Math.min(sum,diff);
            left++;
            right++;
        }
        return sum;
    }
}