class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum=nums[0];
        int i=0;
        int currentSum = 0;
        while(i<nums.length){
            if((nums[i] > currentSum) && (currentSum < 0)){
                // int start = 0;
                // while((nums[i] > currentSum) && (start < i)){
                //     currentSum -= nums[start++];
                // }
                currentSum = 0;
            }
            currentSum+=nums[i];
            if(currentSum > maxSum) maxSum = currentSum;
            i++;

        }
        // for(int i=0;i<nums.length-1;i++){
        //     int currentSum=nums[i];
        //     for(int j=i+1;j<nums.length;j++){
        //         currentSum += nums[j];
        //         if(currentSum > maxSum){
        //             maxSum = currentSum;
        //         }
        //     }
        // }
        return maxSum;
    }
}