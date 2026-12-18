class Solution {
    public List<List<Integer>> subsets(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        f(0,arr,curr,ans);
        return ans;
    }
    public void f(int i,int[] arr,List<Integer> curr,List<List<Integer>> ans){
        if(i == arr.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        //pick
        curr.add(arr[i]);
        f(i+1,arr,curr,ans);
        curr.remove(curr.size()-1);

        //not pick
        f(i+1,arr,curr,ans);
    }
}