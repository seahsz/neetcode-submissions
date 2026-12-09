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

        int shortest = 100001;
        int start = 0;

        // find the appropriate start
        for (int i = start; i < s.length(); i++) {
            char curr = s.charAt(i);
            if (required[curr] != 0) {
                start = i;
                break;
            }
        }

        // Try to see if the first stint fulfills t
        for (int i = start; i < start + t.length(); i++) {
            if (i >= s.length()) {
                return "";
            }
            char c = s.charAt(i);
            required[c]--;
        }

        int shortestStart = 0;
        int end = 0;

        if (checkFulfill(required)) {
            return s.substring(start, start + t.length());
        }

        for (int i = start + t.length(); i < s.length(); i++) {
            char curr = s.charAt(i);
            required[curr]--;
            while (start < s.length() && required[s.charAt(start)] < 0) {
                required[s.charAt(start)]++;
                start++;
            }
            if (checkFulfill(required)) {
                if (i - start + 1 < shortest) {
                    end = i + 1;
                    shortestStart = start;
                    shortest = Math.min(shortest, end - shortestStart);
                    // Optional --> Just to end earlier if possible
                    if (shortest == t.length()) {
                        return s.substring(shortestStart, end);
                    }
                }
            }
        }

        return s.substring(shortestStart, end);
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
