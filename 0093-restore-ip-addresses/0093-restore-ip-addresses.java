
import java.util.*;

class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        backtrack(s, 0, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(String s, int index, int count,
                           List<String> parts, List<String> result) {

        // If 4 parts are formed
        if (count == 4) {
            if (index == s.length()) {
                result.add(String.join(".", parts));
            }
            return;
        }

        // Try segments of length 1, 2 and 3
        for (int len = 1; len <= 3; len++) {

            if (index + len > s.length())
                break;

            String part = s.substring(index, index + len);

            // Leading zero is not allowed
            if (part.length() > 1 && part.charAt(0) == '0')
                break;

            int num = Integer.parseInt(part);

            // IP segment must be between 0 and 255
            if (num > 255)
                break;

            parts.add(part);

            backtrack(s, index + len, count + 1, parts, result);

            // Backtracking
            parts.remove(parts.size() - 1);
        }
    }
}
