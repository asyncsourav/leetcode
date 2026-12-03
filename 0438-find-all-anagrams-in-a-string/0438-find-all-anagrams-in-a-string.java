class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        
        List<Integer> res = new ArrayList<>();
        if (s.length() < p.length()) return res;

        HashMap<Character, Integer> map = new HashMap<>();

        for (char c : p.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0)+1);
        }

        int left = 0; 
        int right = 0;
        int count = p.length();

        while (right < s.length()) {
            char r = s.charAt(right);

            if (map.containsKey(r)) {
                if (map.get(r) > 0) {
                    count--;
                }
                map.put(r, map.get(r)-1);
            }

            right++;

            if (right - left == p.length()) {

                if (count == 0) {
                    res.add(left);
                }

                char l = s.charAt(left);
                if (map.containsKey(l)) {
                    if (map.get(l) >= 0) {
                        count++;
                    }
                    map.put(l, map.get(l)+1);
                }
                left++;
            }
        }

        return res;
    }
}