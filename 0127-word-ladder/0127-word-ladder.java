class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> dict) {
        HashSet<String> wordList = new HashSet<>(dict);
        if (!wordList.contains(endWord)) {
            return 0;
        }

        Queue<String> q = new LinkedList<>();
        q.add(beginWord);
        wordList.remove(beginWord);
        
        int ans = 1;

        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                String curr = q.poll();
                char[] arr = curr.toCharArray();
                
                for (int j = 0; j < arr.length; j++) {
                    char org = arr[j];
                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        arr[j] = ch;
                        String changed = new String(arr);
                        
                        if (changed.equals(endWord)) {
                            return ans + 1;
                        }
                        
                        if (wordList.contains(changed)) {
                            q.add(changed);
                            wordList.remove(changed);
                        }
                    }
                    arr[j] = org;
                }
            }
            ans++;
        }

        return 0;
    }
}
