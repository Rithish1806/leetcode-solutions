class Solution {
    public List<List<Integer>> combinationSum2(int[] arr, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        Arrays.sort(arr);
        f(0,target,temp,arr,ans);
        return ans;
    }
    public void f(int i,int target,List<Integer> temp,int[] arr,List<List<Integer>> ans){
        if(target == 0){
            ans.add(new ArrayList<>(temp));
            return;
        }

        for(int j=i;j<arr.length;j++){
            if(j>i && arr[j]==arr[j-1]){
                continue;
            }
            if(j>arr.length)break;

            //pick
            if(arr[j]>target){
                break;
            }
            temp.add(arr[j]);
            f(j+1,target-arr[j],temp,arr,ans);
            temp.remove(temp.size()-1);
        }
    }
}