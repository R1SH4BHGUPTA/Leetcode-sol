import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        int[] count = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j += i) {
                count[i] += freq[j];
            }
        }

        int[][] arr = new int[n][2];

        for (int i = 0; i < n; i++) {
            arr[i][0] = items[i][1];
            arr[i][1] = count[items[i][0]] - 1;
        }

        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        long remaining = budget;
        long ans = 0;

        for (int[] item : arr) {
            long price = item[0];
            int freeCount = item[1];

            if (price > 2L * minPrice) {
                break;
            }

            if (freeCount == 0) {
                continue;
            }

            long canBuy = remaining / price;

            if (canBuy == 0) {
                break;
            }

            long buy = Math.min((long) freeCount, canBuy);

            ans += 2 * buy;
            remaining -= buy * price;

            if (buy < freeCount) {
                break;
            }
        }

        ans += remaining / minPrice;

        return (int) ans;
    }
}