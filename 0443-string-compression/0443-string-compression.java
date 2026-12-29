class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int i = 0;
        int index = 0;
        while(i<n){
            char ch = chars[i];
            int count = 0;
            while(i<n && ch==chars[i]){
                count++;
                i++;
            }
            chars[index++] = ch;
            if(count>1){
                String num = String.valueOf(count);
                for(int j=0;j<num.length();j++){
                    chars[index++] = num.charAt(j);
                }
            }
        }
        return index;
    }
}