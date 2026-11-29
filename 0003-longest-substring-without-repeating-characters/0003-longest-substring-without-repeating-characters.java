class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s==null || s.length()==0){
            return 0;
        }
        if(s.length()==1){
            return 1;
        }
        HashSet<Character> map = new HashSet<>();
        int left = 0;
        int right = 0;
        int ans = 0;
        while(right<s.length()){
            char ch = s.charAt(right);
            while(map.contains(ch)){
                map.remove(s.charAt(left));
                left++;
            }
            map.add(ch);
            ans = Math.max(ans,right-left+1);
            right++;
        }
        return ans;
    }
}