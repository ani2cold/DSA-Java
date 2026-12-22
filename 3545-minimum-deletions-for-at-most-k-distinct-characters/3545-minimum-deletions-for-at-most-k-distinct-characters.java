import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        List<Integer> counts = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                counts.add(f);
            }
        }

        Collections.sort(counts);

        int deletions = 0;
        int distinct = counts.size();

        while (distinct > k) {
            deletions += counts.get(0);
            counts.remove(0);
            distinct--;
        }

        return deletions;
    }
}