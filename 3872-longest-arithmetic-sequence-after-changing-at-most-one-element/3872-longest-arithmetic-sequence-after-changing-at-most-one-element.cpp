
class Solution {
public:
    int longestArithmetic(vector<int>& nums) {
        int n = nums.size();

        if (n <= 2) return n;

        vector<int> l(n, 2), r(n, 2);

        for (int i = 1; i < n; i++) {
            if (i >= 2 &&
                nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {
                l[i] = l[i - 1] + 1;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            if (i + 2 < n &&
                nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {
                r[i] = r[i + 1] + 1;
            }
        }

        int ans = 2;

        for (int i = 0; i < n; i++) {
            ans = max(ans, l[i]);
            ans = max(ans, r[i]);

            // Change first or last element
            if (i == 0)
                ans = max(ans, r[1] + 1);

            if (i == n - 1)
                ans = max(ans, l[n - 2] + 1);

            // Change an element in the middle
            if (i > 0 && i < n - 1) {
                long long sum =
                    (long long)nums[i - 1] + nums[i + 1];

                if (sum % 2 == 0) {
                    long long d = nums[i + 1] - nums[i - 1];

                    int left = 1, right = 1;

                    if (i >= 2 &&
                        nums[i - 1] - nums[i - 2] == d / 2)
                        left = l[i - 1];

                    if (i + 2 < n &&
                        nums[i + 2] - nums[i + 1] == d / 2)
                        right = r[i + 1];

                    ans = max(ans, left + 1 + right);
                }

                // Use one side of the changed element
                ans = max(ans, l[i - 1] + 1);
                ans = max(ans, r[i + 1] + 1);
            }
        }

        return min(ans, n);
    }
};
