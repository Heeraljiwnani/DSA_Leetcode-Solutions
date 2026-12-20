
import java.util.*;

class Solution {

    public int smallestUniqueSubarray(int[] nums) {

        int n = nums.length;

        int low = 1;
        int high = n;
        int ans = n;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (hasUnique(nums, mid)) {

                ans = mid;
                high = mid - 1;

            } else {

                low = mid + 1;
            }
        }

        return ans;
    }

    private boolean hasUnique(int[] nums, int len) {

        int n = nums.length;

        long base = 1000003;
        long mod = 1000000007;

        long power = 1;

        for (int i = 1; i < len; i++) {
            power = (power * base) % mod;
        }

        long hash = 0;

        HashMap<Long, Integer> freq = new HashMap<>();

        // Calculate first window hash
        for (int i = 0; i < len; i++) {
            hash = (hash * base + nums[i]) % mod;
        }

        freq.put(hash, 1);

        // Calculate remaining window hashes
        for (int i = len; i < n; i++) {

            hash = (hash - nums[i - len] * power % mod + mod) % mod;

            hash = (hash * base + nums[i]) % mod;

            freq.put(hash, freq.getOrDefault(hash, 0) + 1);
        }

        // Check for a unique subarray
        for (int count : freq.values()) {

            if (count == 1) {
                return true;
            }
        }

        return false;
    }
}
