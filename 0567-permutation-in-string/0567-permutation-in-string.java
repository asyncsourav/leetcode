class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        if (s1.length() > s2.length())
            return false;

        int freq[] = new int[26];

        for (char ch : s1.toCharArray()) {
            freq[ch - 'a']++;
        }

        
        int left = 0;
        int right = 0;
        int required = s1.length();


        while (right < s2.length()) {
            char ch = s2.charAt(right);

            // if the character is needed
            if (freq[ch - 'a'] > 0)
                required--;

            freq[ch - 'a']--;
            right++;

            // if the size of window is more than s1
            if (right - left > s1.length()) {
                char leftChar = s2.charAt(left);

                if (freq[leftChar - 'a'] >= 0)
                    required++;

                freq[leftChar - 'a']++;
                left++;
            }

            if (required == 0)
                return true;
        }

        return false;
    }
}