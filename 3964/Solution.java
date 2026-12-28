class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n, i + v + 1);

                diff[l]++;
                diff[r]--;
            }
        }

        diff[n]++;

        int coverage = 0;
        int len = 0;
        int ans = 0;

        for (int i = 0; i <= n; i++) {
            coverage += diff[i];

            if (coverage > 0) {
                ans += (len + 2) / 3;
                len = 0;
            } else {
                len++;
            }
        }

        return ans;
    }
}
