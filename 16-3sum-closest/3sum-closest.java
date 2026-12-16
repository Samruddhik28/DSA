
class Solution {
    public int threeSumClosest(int[] nums, int target) {
        // 1. Sort the array to enable the two-pointer technique
        Arrays.sort(nums);
        
        // Initialize closestSum with the sum of the first three elements
        int closestSum = nums[0] + nums[1] + nums[2];
        
        // 2. Fix the first element one by one
        for (int i = 0; i < nums.length - 2; i++) {
            int left = i + 1;
            int right = nums.length - 1;
            
            // 3. Use two pointers to find the best pair for nums[i]
            while (left < right) {
                int currentSum = nums[i] + nums[left] + nums[right];
                
                // Update closestSum if the current triplet is closer to target
                if (Math.abs(target - currentSum) < Math.abs(target - closestSum)) {
                    closestSum = currentSum;
                }
                
                // Move pointers based on comparison with target
                if (currentSum < target) {
                    left++;  // Need a larger sum
                } else if (currentSum > target) {
                    right--; // Need a smaller sum
                } else {
                    return currentSum; // Exact match found (distance = 0)
                }
            }
        }
        
        return closestSum;
    }
}