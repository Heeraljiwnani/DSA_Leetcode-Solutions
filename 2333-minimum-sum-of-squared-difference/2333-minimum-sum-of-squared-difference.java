
class Solution {

    public long minSumSquareDiff(int[] nums1, int[] nums2,
                                 int k1, int k2) {

        int[] freq = new int[100001];

        long k = (long) k1 + k2;
        long sum = 0;
        int max = 0;

        for (int i = 0; i < nums1.length; i++) {

            int diff = Math.abs(nums1[i] - nums2[i]);

            freq[diff]++;
            sum += (long) diff * diff;

            max = Math.max(max, diff);
        }

        if (k >= sumOfDifferences(freq)) {
            return 0;
        }

        for (int i = max; i > 0 && k > 0; i--) {

            if (freq[i] == 0) {
                continue;
            }

            long operations = Math.min(k, freq[i]);

            sum -= operations * (2L * i - 1);

            freq[i] -= (int) operations;
            freq[i - 1] += (int) operations;

            k -= operations;
        }

        return sum;
    }

    private long sumOfDifferences(int[] freq) {

        long total = 0;

        for (int i = 1; i < freq.length; i++) {
            total += (long) i * freq[i];
        }

        return total;
    }
}
