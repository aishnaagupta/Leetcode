
class Solution {
    public List<Integer> findSubstring(String s, String[] words) {

        List<Integer> ans = new ArrayList<>();

        int len = s.length();
        int n = words.length;
        int wordSize = words[0].length();

        int windowSize = n * wordSize;

        if (windowSize > len) {
            return ans;
        }

        HashMap<String, Integer> freq = new HashMap<>();

        for (String word : words) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }

        // Try all starting alignments
        for (int i = 0; i < wordSize; i++) {

            int left = i;
            int right = i;
            int count = 0;

            HashMap<String, Integer> seen = new HashMap<>();

            while (right + wordSize <= len) {

                String word = s.substring(right, right + wordSize);
                right += wordSize;

                // Word is not required
                if (!freq.containsKey(word)) {
                    seen.clear();
                    count = 0;
                    left = right;
                }

                else {

                    seen.put(word, seen.getOrDefault(word, 0) + 1);
                    count++;

                    // Too many occurrences of this word
                    while (seen.get(word) > freq.get(word)) {

                        String leftWord = s.substring(left, left + wordSize);

                        seen.put(leftWord, seen.get(leftWord) - 1);

                        count--;
                        left += wordSize;
                    }

                    // Found all required words
                    if (count == n) {
                        ans.add(left);

                        // Remove the first word to search for overlapping matches
                        String leftWord = s.substring(left, left + wordSize);

                        seen.put(leftWord, seen.get(leftWord) - 1);

                        count--;
                        left += wordSize;
                    }
                }
            }
        }

        return ans;
    }
}
