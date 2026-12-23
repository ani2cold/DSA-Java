class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];

        Arrays.fill(last, -1);

        long total = 0;
        long appeal = 0;

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';

            appeal += i - last[c];
            total += appeal;

            last[c] = i;
        }

        return total;
    }
}