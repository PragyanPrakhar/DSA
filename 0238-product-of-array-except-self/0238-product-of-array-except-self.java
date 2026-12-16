class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int preceedingProduct[] = new int[nums.length];
        int nextProduct[]=new int[nums.length];
        preceedingProduct[0]=1;
        nextProduct[nums.length-1]=1;
        for(int i=1;i<nums.length;i++){
            preceedingProduct[i] = preceedingProduct[i-1] * nums[i-1];
            nextProduct[n-i-1] = nextProduct[n-i] * nums[n-i];
        }
        int ans[]=new int[n];
        for(int i=0;i<n;i++){
            ans[i] = preceedingProduct[i] * nextProduct[i];
        }
        return ans;
    }
}