class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 3);
        Set<Integer> states = new HashSet<>();
        int combinations = 1 << 4;

        for (int mask = 0; mask < combinations; mask++) {
            int count = Integer.bitCount(mask);

            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            int state = 0;

            for (int i = 0; i < n; i++) {
                int bulb = 1;

                if ((mask & 1) != 0) {
                    bulb ^= 1;
                }
                if ((mask & 2) != 0 && (i + 1) % 2 == 0) {
                    bulb ^= 1;
                }
                if ((mask & 4) != 0 && (i + 1) % 2 == 1) {
                    bulb ^= 1;
                }
                if ((mask & 8) != 0 && i % 3 == 0) {
                    bulb ^= 1;
                }

                state = (state << 1) | bulb;
            }

            states.add(state);
        }

        return states.size();
    }
}