//Return min substring from string S which contains all the elements from string T 
public class MINSubstri {
    
    public static void main(String[] args) {
        System.out.println(minWindow("ADOBECODEBANC", "ABC")); // BANC
        System.out.println(minWindow("a", "a"));               // a
        System.out.println(minWindow("a", "aa"));               // ""
    }

    static String minWindow(String s, String t) {
        if (s.length() == 0 || t.length() == 0) return "";

        int[] need = new int[128];   // required counts from T
        int[] window = new int[128]; // current window counts

        for (char c : t.toCharArray()) {
            need[c]++;
        }

        int required = t.length(); // total chars still needed (with duplicates)
        int left = 0;
        int minLen = Integer.MAX_VALUE;
        int minStart = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            window[c]++;

            // only counts as "satisfied" if we haven't over-filled beyond what's needed
            if (window[c] <= need[c]) {
                required--;
            }

            // shrink while window is fully valid
            while (required == 0) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    minStart = left;
                }

                char leftChar = s.charAt(left);
                window[leftChar]--;
                if (window[leftChar] < need[leftChar]) {
                    required++;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart + minLen);
    }
}