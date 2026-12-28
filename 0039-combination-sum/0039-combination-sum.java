class Solution {
    public List<List<Integer>> combinationSum(int[] arr, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        f(0,target,temp,arr,ans);
        return ans;
    }

    public void f(int i,int target,List<Integer> temp,int[] arr,List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(i>=arr.length){
            return;
        }
        //pick
        if(arr[i]<=target){
            temp.add(arr[i]);
            f(i,target-arr[i],temp,arr,ans);
            temp.remove(temp.size()-1);
        }
        //not pick
        f(i+1,target,temp,arr,ans);
    }
}