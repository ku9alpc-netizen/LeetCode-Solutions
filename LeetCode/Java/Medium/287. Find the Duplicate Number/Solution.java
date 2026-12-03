class Solution {
    public int findDuplicate(int[] nums) {
        // Step 1: Sort the array (modifies input)
        Arrays.sort(nums);
        
        // Step 2: Check adjacent elements for duplicates
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                return nums[i];
            }
        }
        
        return -1;
    }
}