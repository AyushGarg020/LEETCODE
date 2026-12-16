class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        // leftLen[i]: length of the longest non-decreasing run ending at index i
        int[] leftLen = new int[n];
        // rightLen[i]: length of the longest non-decreasing run starting at index i
        int[] rightLen = new int[n];

        // Every single element forms a run of length 1 by default
        Arrays.fill(leftLen, 1);
        Arrays.fill(rightLen, 1);

        // The answer is at least 1 (a single element)
        int ans = 1;

        // Build leftLen: extend the run while the array stays non-decreasing
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                leftLen[i] = leftLen[i - 1] + 1;
                ans = Math.max(ans, leftLen[i]);
            }
        }

        // Build rightLen: extend the run from right to left while non-decreasing
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                rightLen[i] = rightLen[i + 1] + 1;
            }
        }

        // Try deleting each element i and see how long a run we can form
        for (int i = 0; i < n; i++) {
            // Length of the run that ends just before i (0 if i is the first element)
            int prevLen = (i - 1 < 0) ? 0 : leftLen[i - 1];
            // Length of the run that starts just after i (0 if i is the last element)
            int nextLen = (i + 1 >= n) ? 0 : rightLen[i + 1];

            if (i - 1 >= 0 && i + 1 < n && nums[i - 1] > nums[i + 1]) {
                // After deleting i, the left and right runs cannot be joined
                // because nums[i-1] > nums[i+1] breaks the non-decreasing order.
                // So we can only keep one side (plus the deleted slot's contribution of 1).
                ans = Math.max(ans, Math.max(prevLen + 1, nextLen + 1));
            } else {
                // The two surrounding runs can be merged after deleting i.
                ans = Math.max(ans, prevLen + nextLen + 1);
            }
        }

        return ans;
    }
}