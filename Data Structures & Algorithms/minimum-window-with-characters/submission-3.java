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

        int shortestStart = 0, shortestEnd = 0;
        int shortest = Integer.MAX_VALUE;
        int start = 0, end = 0;

        while (end < s.length()) {
            while (!checkFulfill(required) && end < s.length()) {
                required[s.charAt(end)]--;
                end++;
            }

            while(checkFulfill(required)) {
                // Fast end: if already = t.length, that is the shortest it can be [OPTIONAL]
                int currLength = end - start;
                if (currLength == t.length()) {
                    return s.substring(start, end);
                }
                
                // Check if shortest
                if (currLength < shortest) {
                    shortest = currLength;
                    shortestStart = start;
                    shortestEnd = end;
                }

                required[s.charAt(start)]++;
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
