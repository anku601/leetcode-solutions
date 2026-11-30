class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int sum=0;

        for(int i=0;i<k;i++){
            sum+=cardPoints[i];
        }

        int maxSum= sum;
        int end= n-1;
        int j=k-1;


        for(int i=0;i<k;i++){

            sum=sum-cardPoints[j];

            sum+=cardPoints[end];

            maxSum=Math.max(maxSum,sum);
            j--;
            end--;
        }

        return maxSum;
        
        
    }
}