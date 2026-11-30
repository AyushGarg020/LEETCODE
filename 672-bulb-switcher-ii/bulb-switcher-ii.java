class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 3);
        if (presses == 0) {
            return 1;
        }
        if (presses == 1) {
            return n == 1 ? 2 : (n == 2 ? 3 : 4);
        }
        if (presses == 2) {
            return n == 1 ? 2 : (n == 2 ? 4 : 7);
        }
        return 1 << n;
    }
}

/*import java.util.HashSet;
import java.util.Set;

class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 3);
        Set<Integer> seen = new HashSet<>();

        // Iterate over all 16 combinations of pressing switches 1, 2, 3, and 4
        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);
            
            // A combination is valid if we have enough presses and parity matches
            if (count <= presses && (presses - count) % 2 == 0) {
                int state = 0;
                
                // Button 1: flip all
                if ((mask & 1) != 0) state ^= 0b111;
                // Button 2: flip even (bulb 2 -> index 1)
                if ((mask & 2) != 0) state ^= 0b010;
                // Button 3: flip odd (bulbs 1, 3 -> indices 0, 2)
                if ((mask & 4) != 0) state ^= 0b101;
                // Button 4: flip 3k + 1 (bulb 1 -> index 0)
                if ((mask & 8) != 0) state ^= 0b001;

                // Keep only the lowest n bits
                state &= (1 << n) - 1;
                seen.add(state);
            }
        }

        return seen.size();
    }
}*/
/*
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 3);
        // Since states repeat every 2 presses after 3, cap presses at 4
        presses = Math.min(presses, 4);

        // Start with all n bulbs ON (e.g., for n=3, 111 in binary = 7)
        int initialState = (1 << n) - 1;
        int mask = (1 << n) - 1;

        Queue<Integer> queue = new LinkedList<>();
        queue.offer(initialState);

        // The 4 button toggle masks for the first 3 bulbs
        int[] buttons = {
            0b111, // Button 1: flip all
            0b010, // Button 2: flip even (bulb 2)
            0b101, // Button 3: flip odd (bulbs 1, 3)
            0b001  // Button 4: flip 3k + 1 (bulb 1)
        };

        for (int step = 0; step < presses; step++) {
            int size = queue.size();
            Set<Integer> nextLevel = new HashSet<>();

            for (int i = 0; i < size; i++) {
                int curr = queue.poll();
                for (int btn : buttons) {
                    int next = (curr ^ btn) & mask;
                    if (nextLevel.add(next)) {
                        queue.offer(next);
                    }
                }
            }
        }

        return queue.size();
    }
}*/
/*import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 3);
        presses = Math.min(presses, 4);

        // Start with all bulbs ON (true)
        boolean[] start = new boolean[n];
        Arrays.fill(start, true);

        Set<String> states = new HashSet<>();
        states.add(Arrays.toString(start));

        for (int p = 0; p < presses; p++) {
            Set<String> nextStates = new HashSet<>();

            for (String s : states) {
                for (int btn = 1; btn <= 4; btn++) {
                    boolean[] bulbs = parse(s, n);
                    pressButton(bulbs, btn);
                    nextStates.add(Arrays.toString(bulbs));
                }
            }
            states = nextStates;
        }

        return states.size();
    }

    private void pressButton(boolean[] bulbs, int btn) {
        for (int i = 0; i < bulbs.length; i++) {
            int bulbNum = i + 1; // 1-indexed bulb number
            if (btn == 1) bulbs[i] = !bulbs[i];                     // All
            if (btn == 2 && bulbNum % 2 == 0) bulbs[i] = !bulbs[i]; // Even
            if (btn == 3 && bulbNum % 2 == 1) bulbs[i] = !bulbs[i]; // Odd
            if (btn == 4 && bulbNum % 3 == 1) bulbs[i] = !bulbs[i]; // 3k + 1
        }
    }

    private boolean[] parse(String s, int n) {
        boolean[] res = new boolean[n];
        String[] parts = s.substring(1, s.length() - 1).split(", ");
        for (int i = 0; i < n; i++) {
            res[i] = Boolean.parseBoolean(parts[i]);
        }
        return res;
    }
}*/