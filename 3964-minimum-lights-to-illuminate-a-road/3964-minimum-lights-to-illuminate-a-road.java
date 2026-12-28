class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark coverage of existing bulbs using difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        boolean[] covered = new boolean[n];
        int active = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];
            covered[i] = active > 0;
        }

        int count = 0;

        // Greedily cover every remaining position
        for (int i = 0; i < n; i++) {
            if (!covered[i]) {
                int pos = Math.min(n - 1, i + 1);

                int left = Math.max(0, pos - 1);
                int right = Math.min(n - 1, pos + 1);

                for (int j = left; j <= right; j++) {
                    covered[j] = true;
                }

                count++;
            }
        }

        return count;
    }
}