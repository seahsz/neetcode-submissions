class Solution {
    public String minWindow(String s, String t) {
        if (t.length() > s.length()) {
            return "";
        }

        // create frequency table for t
        // not the most ideal --> can shorten to 52 but code will be a lil confusing
        int[] required = new int[128];
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            required[c]++;
        }

        int missing = t.length();

        int shortestStart = 0, shortestEnd = 0;
        int shortest = Integer.MAX_VALUE;
        int start = 0, end = 0;

        while (end < s.length()) {

            char c = s.charAt(end);

            if (required[c] > 0) {
                missing--;
            }

            required[c]--;
            end++;

            // Shrink window while valid
            while(missing == 0) {
                int currLength = end - start;
                // Check if shortest
                if (currLength < shortest) {
                    shortest = currLength;
                    shortestStart = start;
                    shortestEnd = end;
                }

                char left = s.charAt(start);

                required[left]++;

                if (required[left] > 0) {
                    missing++;
                }

                start++;
            }
        }

        return s.substring(shortestStart, shortestEnd);
    }

    private boolean checkFulfill(int[] freq) {
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                return false;
            }
        }
        return true;
    }
}
