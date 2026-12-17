class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] leftLen = new int[n];
        int[] rightLen = new int[n];
        int[] leftDiff = new int[n];
        int[] rightDiff = new int[n];

        leftLen[0] = 1;
        int answer = 1;

        for (int i = 1; i < n; i++) {
            int diff = nums[i] - nums[i - 1];
            leftDiff[i] = diff;

            if (i > 1 && leftDiff[i - 1] == diff) {
                leftLen[i] = leftLen[i - 1] + 1;
            } else {
                leftLen[i] = 2;
            }

            answer = Math.max(answer, leftLen[i]);
        }

        if (answer == n) {
            return n;
        }

        answer++;
        rightLen[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            int diff = nums[i + 1] - nums[i];
            rightDiff[i] = diff;

            if (i < n - 2 && rightDiff[i + 1] == diff) {
                rightLen[i] = rightLen[i + 1] + 1;
            } else {
                rightLen[i] = 2;
            }
        }

        for (int i = 1; i < n - 1; i++) {
            int difference = nums[i + 1] - nums[i - 1];

            if (difference % 2 != 0) {
                continue;
            }

            int diff = difference / 2;

            if (leftDiff[i - 1] == diff) {
                answer = Math.max(answer, leftLen[i - 1] + 2);
            }

            if (rightDiff[i + 1] == diff) {
                answer = Math.max(answer, rightLen[i + 1] + 2);
            }

            if (leftDiff[i - 1] == diff &&
                rightDiff[i + 1] == diff) {
                answer = Math.max(
                    answer,
                    leftLen[i - 1] + rightLen[i + 1] + 1
                );
            }
        }

        return answer;
    }
}