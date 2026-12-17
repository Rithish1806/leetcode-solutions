class Solution {
    public List<List<Integer>> subsets(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        solve(0,arr,curr,ans);
        return ans;
    }
    private void solve(int i,int[] arr,List<Integer> curr,List<List<Integer>> ans){
        if(i == arr.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        //pick the curr element
        curr.add(arr[i]);
        solve(i+1,arr,curr,ans);
        curr.remove(curr.size()-1);

        //not pick
        solve(i+1,arr,curr,ans);
    }
}