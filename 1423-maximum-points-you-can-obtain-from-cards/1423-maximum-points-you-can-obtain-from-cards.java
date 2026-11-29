class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int left=0;
        int right=0;
        int maxsum=0;
        for(int i=0;i<k;i++){
            left=left+cardPoints[i];
            maxsum=(left+right);
        }
        int rightindex=cardPoints.length-1;
        for(int i=k-1;i>=0;i--){
            left=left-cardPoints[i];
            right=right+cardPoints[rightindex];
            rightindex--;
            maxsum=Math.max(maxsum,left+right);
        }
        return maxsum;
    }
}