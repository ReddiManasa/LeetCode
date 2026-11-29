class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] hash=new int[256];
        Arrays.fill(hash,-1);
        int left=0;
        int right=0;
        int maxlen=0;
        while(right<s.length()){
            char c=s.charAt(right);
            if(hash[c]!=-1){
                if(hash[c]>=left){
                    left=hash[c]+1;
                }
            }
            int len=right-left+1;
            maxlen=Math.max(len,maxlen);
            hash[c]=right;
            right++;
        }
        return maxlen;
    }
}