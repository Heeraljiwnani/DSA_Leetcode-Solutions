
class Solution {

    public int minSwap(int[] nums1, int[] nums2) {

        int n = nums1.length;

        int keep = 0;
        int swap = 1;

        for (int i = 1; i < n; i++) {

            int keep2 = Integer.MAX_VALUE;
            int swap2 = Integer.MAX_VALUE;

            // Case 1: Both arrays are increasing without swapping
            if (nums1[i] > nums1[i - 1] &&
                nums2[i] > nums2[i - 1]) {

                keep2 = keep;
                swap2 = swap + 1;
            }

            // Case 2: Both arrays are increasing by swapping
            if (nums1[i] > nums2[i - 1] &&
                nums2[i] > nums1[i - 1]) {

                keep2 = Math.min(keep2, swap);
                swap2 = Math.min(swap2, keep + 1);
            }

            keep = keep2;
            swap = swap2;
        }

        return Math.min(keep, swap);
    }
}
