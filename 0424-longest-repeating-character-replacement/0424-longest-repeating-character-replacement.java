class Solution {
    public int characterReplacement(String s, int k) {
        int m = 0;
        for (char target = 'A'; target <= 'Z'; target++) {
            int i = 0; int j = 0; int t = k;
            while (j < s.length()) {
                if (s.charAt(j) != target) {    t--;    }
                while (t < 0) {
                    if (s.charAt(i) != target) {    t++;    }
                    i++;
                }
                m = Math.max(m, (j - i + 1));
                j++;
            }
        }
        return m;
    }
}