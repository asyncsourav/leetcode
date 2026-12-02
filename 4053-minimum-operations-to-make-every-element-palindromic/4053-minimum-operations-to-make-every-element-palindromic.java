
import java.util.*;

class Solution {

    static List<Long>[] pal = new ArrayList[2];

    static {
        pal[0] = new ArrayList<>();
        pal[1] = new ArrayList<>();

        // Generate all positive palindromes
        for (int i = 1; i <= 100000; i++) {
            String s = String.valueOf(i);

            String rev1 = new StringBuilder(s).reverse().toString();

            String rev2 = new StringBuilder(
                s.substring(0, s.length() - 1)
            ).reverse().toString();

            long p1 = Long.parseLong(s + rev1);
            long p2 = Long.parseLong(s + rev2);

            pal[(int)(p1 % 2)].add(p1);
            pal[(int)(p2 % 2)].add(p2);
        }

        pal[0].sort(Long::compare);
        pal[1].sort(Long::compare);
    }

    public long minOperations(int[] nums) {

        long ans = 0;

        for (int x : nums) {

            // Only palindromes with the same parity
            // can be reached using operations of +/- 2.
            List<Long> list = pal[x % 2];

            int l = 0;
            int r = list.size();

            // Lower bound: first palindrome >= x
            while (l < r) {
                int mid = l + (r - l) / 2;

                if (list.get(mid) < x) {
                    l = mid + 1;
                } else {
                    r = mid;
                }
            }

            long diff = Long.MAX_VALUE;

            // Check next palindrome
            if (l < list.size()) {
                diff = list.get(l) - x;
            }

            // Check previous palindrome
            if (l > 0) {
                diff = Math.min(
                    diff,
                    x - list.get(l - 1)
                );
            }

            ans += diff / 2;
        }

        return ans;
    }
}
