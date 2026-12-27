
class Solution {
    public boolean checkPossibility(int[] nums) {

        int count = 0;

        for (int i = 0; i < nums.length - 1; i++) {

            if (nums[i] > nums[i + 1]) {

                count++;

                // More than one violation
                if (count > 1) {
                    return false;
                }

                // Modify current element if possible
                if (i == 0 || nums[i - 1] <= nums[i + 1]) {
                    nums[i] = nums[i + 1];
                }

                // Otherwise modify next element
                else {
                    nums[i + 1] = nums[i];
                }
            }
        }

        return true;
    }
}
