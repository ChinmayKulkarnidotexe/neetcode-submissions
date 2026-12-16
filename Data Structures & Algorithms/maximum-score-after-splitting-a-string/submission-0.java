class Solution {
    public int maxScore(String s) {
        int n = s.length();
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = (s.charAt(0) == '0') ? 1 : 0;
        for (int i = 1; i < n; i++) {
            if (s.charAt(i) == '0') {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = left[i - 1];
            }
        }

        right[n - 1] = (s.charAt(n - 1) == '1') ? 1 : 0;        
        for (int i = n - 2; i >= 0; i--) {
            if (s.charAt(i) == '1') {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = right[i + 1];
            }
        }

        int result = 0;
        for (int i = 0; i < n - 1; i++) {
            result = Math.max(result, left[i] + right[i + 1]);
        }
        return result;
    }
}