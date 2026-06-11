public class Solution {

    public int maxProfit(final int[] A) {
        if (A.length == 0) {
            return 0;
        }

        int minPrice = A[0];
        int maxProfit = 0;

        for (int i = 1; i < A.length; i++) {
            int profit = A[i] - minPrice;
            maxProfit = Math.max(maxProfit, profit);
            minPrice = Math.min(minPrice, A[i]);
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] prices = {7, 1, 5, 3, 6, 4};

        System.out.println(sol.maxProfit(prices));
    }
}

