class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();

        // Maximum matched characters without replacement
        int noReplace = 0;

        // Maximum matched characters after one replacement
        int oneReplace = -1;

        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);

            int oldNoReplace = noReplace;
            int oldOneReplace = oneReplace;

            // Match without using a replacement
            if (oldNoReplace < n && s.charAt(oldNoReplace) == c) {
                noReplace++;
            }

            // Match after already using one replacement
            if (oldOneReplace >= 0 && oldOneReplace < n
                    && s.charAt(oldOneReplace) == c) {
                oneReplace++;
            }

            // Use the replacement at the current character
            if (oldNoReplace < n) {
                oneReplace = Math.max(oneReplace, oldNoReplace + 1);
            }
        }

        return noReplace == n || oneReplace >= n;
    }
}