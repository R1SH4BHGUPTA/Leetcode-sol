import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] p = new long[n + 1];
        long[] c = new long[n + 1];

        for (int i = 0; i < n; i++) {
            p[i + 1] = p[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;
        long[] prev = new long[n + 1];
        Arrays.fill(prev, INF);
        prev[0] = 0;

        long ans = INF;

        for (int i = 1; i <= n; i++) {
            long[] curr = new long[n + 1];
            Arrays.fill(curr, INF);

            long[] m = new long[n + 1];
            long[] b = new long[n + 1];

            int head = 0;
            int tail = 0;

            for (int j = i; j <= n; j++) {
                int t = j - 1;

                if (prev[t] != INF) {
                    long nm = -c[t];
                    long nb = prev[t];

                    while (tail - head >= 2 &&
                           isBad(m[tail - 2], b[tail - 2],
                                 m[tail - 1], b[tail - 1],
                                 nm, nb)) {
                        tail--;
                    }

                    m[tail] = nm;
                    b[tail] = nb;
                    tail++;
                }

                long x = p[j] + (long) k * i;

                while (head + 1 < tail &&
                       m[head] * x + b[head] >=
                       m[head + 1] * x + b[head + 1]) {
                    head++;
                }

                curr[j] = x * c[j] + m[head] * x + b[head];
            }

            ans = Math.min(ans, curr[n]);
            prev = curr;
        }

        return ans;
    }

    private boolean isBad(long m1, long b1,
                          long m2, long b2,
                          long m3, long b3) {
        return (b2 - b1) * (m2 - m3) >=
               (b3 - b2) * (m1 - m2);
    }
}