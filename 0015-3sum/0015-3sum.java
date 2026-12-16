class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++) {
            if(i>0 && nums[i]==nums[i-1]) continue;
            int target = -nums[i];
            int start = i + 1;
            int end = nums.length - 1;
            while (start < end) {
                if (nums[start] + nums[end] == target) {
                    List<Integer> indices = new ArrayList<>();
                    indices.add(nums[i]);
                    indices.add(nums[start]);
                    indices.add(nums[end]);
                    res.add(indices);
                    start++;
                    end--;
                     // Skip duplicate elements
                    while (start < end && nums[start] == nums[start - 1]) {
                        start++;
                    }
                    while (start < end && nums[end] == nums[end + 1]) {
                        end--;
                    }
                }
                else if (nums[start] + nums[end] > target) {
                    end--;
                } else   {
                    start++;
                }
            }
        }
        return res;
    }
}