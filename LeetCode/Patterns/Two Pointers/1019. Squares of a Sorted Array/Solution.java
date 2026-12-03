class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        
        int left = 0;
        int right = n - 1;
        
        // Fill the result array from right to left (largest to smallest)
        for (int idx = n - 1; idx >= 0; idx--) 
        {
            if (Math.abs(nums[left]) > Math.abs(nums[right])) 
            {
                ans[idx] = nums[left] * nums[left];
                left++;
            } 
            else 
            {
                ans[idx] = nums[right] * nums[right];
                right--;
            }
        }
        
        return ans;
    }
}