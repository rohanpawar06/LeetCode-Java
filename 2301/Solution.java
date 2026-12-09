class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];

        for (int i = 0; i < 128; i++) {
            canReplace[i][i] = true;
        }

        for (char[] mapping : mappings) {
            canReplace[mapping[0]][mapping[1]] = true;
        }

        for (int k = 0; k < 128; k++) {
            for (int i = 0; i < 128; i++) {
                for (int j = 0; j < 128; j++) {
                    canReplace[i][j] |= canReplace[i][k] && canReplace[k][j];
                }
            }
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            int j = 0;

            while (j < m && canReplace[sub.charAt(j)][s.charAt(i + j)]) {
                j++;
            }

            if (j == m) {
                return true;
            }
        }

        return false;
    }
}