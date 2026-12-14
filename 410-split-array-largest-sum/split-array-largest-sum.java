class Solution {
    public int splitArray(int[] nums, int k) {

        int low = 0;
        int high = 0;

        // Find minimum and maximum possible answers
        for (int num : nums) {
            low = Math.max(low, num);
            high += num;
        }

        // Binary Search
        while (low < high) {

            int mid = low + (high - low) / 2;

            int subarrays = 1;
            int sum = 0;

            // Greedy approach
            for (int num : nums) {

                if (sum + num <= mid) {
                    sum += num;
                } else {
                    subarrays++;
                    sum = num;
                }
            }

            if (subarrays <= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}

    