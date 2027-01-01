class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int windowSum = 0;
        int maxSum = 0;
        for(int i=0;i<k;i++){
            windowSum += nums[i];
        }
        maxSum = windowSum;
         
        for(int i=k;i<n;i++){
            windowSum -= nums[i-k];
            windowSum += nums[i];
            maxSum = Math.max(windowSum,maxSum);
        }
        double a = (double) maxSum/k;
        return a;
    }
}