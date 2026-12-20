
import java.util.*;

class Solution {

    public int maxSum(List<Integer> nums, int k) {

        int MOD = 1000000007;

        int[] bitCount = new int[31];

        // Count set bits
        for (int num : nums) {

            for (int bit = 0; bit < 31; bit++) {

                if ((num & (1 << bit)) != 0) {
                    bitCount[bit]++;
                }
            }
        }

        long ans = 0;

        // Construct k numbers
        for (int i = 0; i < k; i++) {

            long num = 0;

            for (int bit = 0; bit < 31; bit++) {

                if (bitCount[bit] > 0) {

                    num |= (1L << bit);

                    bitCount[bit]--;
                }
            }

            ans = (ans + num * num) % MOD;
        }

        return (int) ans;
    }
}
