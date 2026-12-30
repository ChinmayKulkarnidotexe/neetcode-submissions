class Solution {
    public boolean isHappy(int n) {
        Set<Long> seen = new HashSet<>();
        for (int x = 0; x <= 5; x++) {
            long sum = findSum(n);
            if (sum == 1) return true;
            seen.add(sum);
            n = (int)sum;
        }
        return false;
    }

    private static long findSum(long n) {
        long sum = 0;
        while (n != 0) {
            sum += (n % 10) * (n % 10);
            n /= 10;
        }
        return sum;
    }
}
