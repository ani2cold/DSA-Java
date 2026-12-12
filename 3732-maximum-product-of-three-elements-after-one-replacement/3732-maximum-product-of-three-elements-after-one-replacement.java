import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int[] arr = nums.clone();
        Arrays.sort(arr);

        // Find the two largest absolute values
        long first = 0, second = 0;

        for (int num : nums) {
            long val = Math.abs((long) num);

            if (val >= first) {
                second = first;
                first = val;
            } else if (val > second) {
                second = val;
            }
        }

        // Case 1: Replacement is included in the selected triple
        long ans = first * second * 100000L;

        // Case 2: Replacement is outside the selected triple
        if (n >= 4) {
            long product1 = (long) arr[n - 1] * arr[n - 2] * arr[n - 3];
            long product2 = (long) arr[0] * arr[1] * arr[n - 1];

            ans = Math.max(ans, Math.max(product1, product2));
        }

        return ans;
    }
}