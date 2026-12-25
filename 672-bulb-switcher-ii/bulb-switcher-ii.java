import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 3);

        Set<Integer> set = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            int state = (1 << n) - 1;

            for (int i = 1; i <= n; i++) {
                boolean flip = false;

                if ((mask & 1) != 0)
                    flip = true;
                if ((mask & 2) != 0 && i % 2 == 0)
                    flip = !flip;
                if ((mask & 4) != 0 && i % 2 == 1)
                    flip = !flip;
                if ((mask & 8) != 0 && (i - 1) % 3 == 0)
                    flip = !flip;

                if (flip) {
                    state ^= (1 << (i - 1));
                }
            }

            set.add(state);
        }

        return set.size();
    }
}