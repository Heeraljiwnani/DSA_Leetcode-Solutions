
class Solution {
    public int minSwapsCouples(int[] row) {

        int n = row.length;

        // Store the current position of every person
        int[] pos = new int[n];

        for (int i = 0; i < n; i++) {
            pos[row[i]] = i;
        }

        int swaps = 0;

        // Process couples seat by seat
        for (int i = 0; i < n; i += 2) {

            int first = row[i];

            // Find the partner
            int partner = first ^ 1;

            // Check whether they are sitting together
            if (row[i + 1] != partner) {

                // Find partner's current position
                int partnerPos = pos[partner];

                // Person currently sitting beside first
                int other = row[i + 1];

                // Swap the two people
                row[i + 1] = partner;
                row[partnerPos] = other;

                // Update positions
                pos[partner] = i + 1;
                pos[other] = partnerPos;

                swaps++;
            }
        }

        return swaps;
    }
}
