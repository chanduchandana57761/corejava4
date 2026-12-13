import java.util.Arrays;
import java.util.Scanner;

public class MinimumCoins {
    public static int minimumCoins(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int value = 1; value <= amount; value++) {
            for (int coin : coins) {
                if (coin > 0 && coin <= value) dp[value] = Math.min(dp[value], dp[value - coin] + 1);
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] coins = new int[n];
        for (int i = 0; i < n; i++) coins[i] = input.nextInt();
        int amount = input.nextInt();
        System.out.println(amount < 0 ? -1 : minimumCoins(coins, amount));
    }
}
