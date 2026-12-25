import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);

        Set<Integer> states = new HashSet<>();
        states.add((1 << n) - 1);

        int[] masks = new int[4];

        for (int i = 0; i < n; i++) {
            masks[0] |= (1 << i);

            if ((i + 1) % 2 == 0) {
                masks[1] |= (1 << i);
            }

            if ((i + 1) % 2 == 1) {
                masks[2] |= (1 << i);
            }

            if ((i + 1) % 3 == 1) {
                masks[3] |= (1 << i);
            }
        }

        for (int p = 0; p < presses; p++) {
            Set<Integer> next = new HashSet<>();

            for (int state : states) {
                for (int mask : masks) {
                    next.add(state ^ mask);
                }
            }

            states = next;
        }

        return states.size();
    }
}