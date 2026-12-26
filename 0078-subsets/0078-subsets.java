class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans =  new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        f(0,nums,ans,curr);
        return ans;
    }
    public void f(int i,int[] nums, List<List<Integer>> ans,List<Integer> curr){
        if(i==nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }

        //pick
        curr.add(nums[i]);
        f(i+1,nums,ans,curr);
        curr.remove(curr.size()-1);

        //not pick
        f(i+1,nums,ans,curr);
    }
}