
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        if (n <= 2) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, 2);
        Arrays.fill(right, 2);

        // Longest arithmetic subarray ending at i
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Longest arithmetic subarray starting at i
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 2;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);

            // Change first element
            if (i == 0) {
                ans = Math.max(ans, right[1] + 1);
            }

            // Change last element
            if (i == n - 1) {
                ans = Math.max(ans, left[n - 2] + 1);
            }

            // Change middle element
            if (i > 0 && i < n - 1) {
                long longSum =
                    (long) nums[i - 1] + nums[i + 1];

                if (longSum % 2 == 0) {
                    long d = (long) nums[i + 1] - nums[i - 1];

                    int l = 1, r = 1;

                    if (i >= 2 &&
                        nums[i - 1] - nums[i - 2] == d / 2) {
                        l = left[i - 1];
                    }

                    if (i + 2 < n &&
                        nums[i + 2] - nums[i + 1] == d / 2) {
                        r = right[i + 1];
                    }

                    ans = Math.max(ans, l + 1 + r);
                }

                ans = Math.max(ans, left[i - 1] + 1);
                ans = Math.max(ans, right[i + 1] + 1);
            }
        }

        return Math.min(ans, n);
    }
}
