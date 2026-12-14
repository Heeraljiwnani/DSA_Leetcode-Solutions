
class MagicDictionary {

    String[] dict;

    public MagicDictionary() {
        
    }

    public void buildDict(String[] dictionary) {
        dict = dictionary;
    }

    public boolean search(String searchWord) {

        for (String word : dict) {

            // Check if lengths are equal
            if (word.length() != searchWord.length()) {
                continue;
            }

            int count = 0;

            // Compare characters
            for (int i = 0; i < word.length(); i++) {

                if (word.charAt(i) != searchWord.charAt(i)) {
                    count++;
                }

                // More than one difference
                if (count > 1) {
                    break;
                }
            }

            // Exactly one character is different
            if (count == 1) {
                return true;
            }
        }

        return false;
    }
}
