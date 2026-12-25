import java.util.HashSet;
import java.util.Set;

class Solution {
    public int flipLights(int n, int presses) {
        int[] buttons = {63, 42, 21, 9};
        Set<Integer> states = new HashSet<>();

        n = Math.min(n, 6);
        int initial = (1 << n) - 1;

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            if (count <= presses && (presses - count) % 2 == 0) {
                int state = initial;

                for (int i = 0; i < 4; i++) {
                    if ((mask & (1 << i)) != 0) {
                        state ^= buttons[i];
                    }
                }

                states.add(state & initial);
            }
        }

        return states.size();
    }
}
