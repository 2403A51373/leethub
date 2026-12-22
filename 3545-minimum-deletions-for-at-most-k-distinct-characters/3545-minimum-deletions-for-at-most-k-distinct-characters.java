class Solution {
    public int minDeletion(String s, int k) {
        HashSet<Character> hs = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!hs.contains(ch)) {
                hs.add(ch);
            }
        }
        if (hs.size() <= k) {    return 0;    }
        ArrayList<Integer> list = new ArrayList<>();
        for (char ch : hs) {
            int count = 0;
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == ch) {
                    count++;
                }
            }
            list.add(count);
        }
        Collections.sort(list);
        int deletions = 0;
        for (int i = 0; i < hs.size() - k; i++) {
            deletions += list.get(i);
        }

        return deletions;
    }
}
