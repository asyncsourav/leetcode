
class Solution {
    public String minWindow(String s, String t) {

        if (s.length() < t.length() || s.length() == 0 || t.length() == 0)
            return "";

        int freq[] = new int[128];

        for (char c : t.toCharArray()) {
            freq[c]++;
        }

        int left = 0;
        int right = 0;
        int minStart = 0;

        int minLen = Integer.MAX_VALUE;
        int required = t.length();
        char[] chars = s.toCharArray();

        while (right < chars.length) {

            char r = chars[right];

            if (freq[r] > 0) {
                required--;
            }
            freq[r]--;

            while (required == 0) {

                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    minStart = left;
                }

                if (++freq[chars[left]] > 0) {
                    required++;
                }

                left++;
            }

            right++;
        }

        return minLen == Integer.MAX_VALUE
            ? ""
            : s.substring(minStart, minStart + minLen);
    }
}
