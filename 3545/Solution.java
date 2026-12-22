import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;
        for (int count : freq) {
            if (count > 0) {
                distinct++;
            }
        }

        int deletions = 0;
        for (int count : freq) {
            if (distinct <= k) {
                break;
            }

            if (count > 0) {
                deletions += count;
                distinct--;
            }
        }

        return deletions;
    }
}
