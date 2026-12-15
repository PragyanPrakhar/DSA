class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        hm.put(0, 1);

        int currentSum = 0;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            currentSum += nums[i];

            count += hm.getOrDefault(currentSum - k, 0);

            hm.put(currentSum, 
                hm.getOrDefault(currentSum, 0) + 1);
        }

        return count;
    }
}