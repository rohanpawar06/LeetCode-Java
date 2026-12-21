import java.util.HashMap;
import java.util.Map;

class Solution {
    private String s1;
    private String s2;
    private Map<String, Boolean> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.memo = new HashMap<>();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        boolean result = false;

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int value = 0;
            for (int k = i; k < s1.length() && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {
                value = value * 10 + s1.charAt(k) - '0';
                if (dfs(k + 1, j, diff + value)) {
                    result = true;
                    break;
                }
            }
        }

        if (!result && j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int value = 0;
            for (int k = j; k < s2.length() && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {
                value = value * 10 + s2.charAt(k) - '0';
                if (dfs(i, k + 1, diff - value)) {
                    result = true;
                    break;
                }
            }
        }

        if (!result && diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {
            result = dfs(i, j + 1, diff - 1);
        }

        if (!result && diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {
            result = dfs(i + 1, j, diff + 1);
        }

        if (!result && diff == 0 && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && s1.charAt(i) == s2.charAt(j)) {
            result = dfs(i + 1, j + 1, 0);
        }

        memo.put(key, result);
        return result;
    }
}
