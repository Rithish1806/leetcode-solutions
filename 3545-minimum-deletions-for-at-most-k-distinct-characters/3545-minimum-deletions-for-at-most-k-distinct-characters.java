class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        ArrayList<Integer> freq = new ArrayList<>();
        freq.addAll(map.values());
        Collections.sort(freq);
        int remove = freq.size() - k;
        int ans = 0;
        for(int i=0;i<remove;i++){
            ans+=freq.get(i);
        }
        return ans;
    }
}