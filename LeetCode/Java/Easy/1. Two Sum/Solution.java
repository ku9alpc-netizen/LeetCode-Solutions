class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        
        // Pick the first element of the pair
        for (int i = 0; i < n; i++) {
            // Pick the second element (start at i + 1 to avoid using the same element twice)
            for (int j = i + 1; j < n; j++) {
                // Check if the current pair adds up to the target
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j}; // Return their indices immediately
                }
            }
        }
        
        // Fallback return if no valid pair is found (per problem constraints, one always exists)
        return new int[]{};
    }
}