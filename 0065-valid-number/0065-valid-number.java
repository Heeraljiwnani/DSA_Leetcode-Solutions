
class Solution {
    public boolean isNumber(String s) {

        boolean digit = false;
        boolean dot = false;
        boolean exp = false;

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                digit = true;
            }

            else if (c == '+' || c == '-') {

                // Sign is allowed only at beginning
                // or immediately after e/E
                if (i > 0 && s.charAt(i - 1) != 'e'
                         && s.charAt(i - 1) != 'E') {
                    return false;
                }
            }

            else if (c == '.') {

                // Dot cannot appear after exponent
                // or more than once
                if (dot || exp) {
                    return false;
                }

                dot = true;
            }

            else if (c == 'e' || c == 'E') {

                // Exponent must appear only once
                // and must have a digit before it
                if (exp || !digit) {
                    return false;
                }

                exp = true;
                digit = false;
            }

            else {
                return false;
            }
        }

        return digit;
    }
}
