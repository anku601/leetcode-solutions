class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {

        int n= nums.length;
        int cnt=0;

        int j=0;
        int mul=1;

        if (k <= 1) return 0;
        
        for(int i=0;i<n;i++){
            
           mul=mul*nums[i];

           while(mul>=k){
            mul=mul/nums[j];
            j++;
           }
           cnt+=(i-j+1);
        }
        return cnt;

    }
}