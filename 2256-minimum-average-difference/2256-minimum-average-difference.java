class Solution {
    public int minimumAverageDifference(int[] nums) {

        long sum = 0;
        int index = 0;
        long currSum = 0;
        int n = nums.length;
        long minDiff = Long.MAX_VALUE;

        if(n==1){
            return 0;
        }

        for(int i : nums){
            sum += i;
        }

        for(int i=0; i<n; i++){

            currSum += nums[i];

            long diff;

            if( i==n-1 ){
                diff = Math.abs(currSum / (i+1));
            }
            else{
                diff = Math.abs(currSum / (i+1) - (sum - currSum)/(n-i-1));
            }


            if(minDiff > diff){
                minDiff = diff;
                index = i;
            }

        }

        return index;

    }
}