import java.io.BufferedReader;
import java.io.InputStreamReader;

public class TaskTimus1044 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine().trim());

        int k = N / 2;
        int maxSum = 9 * k;

        long[] dp = new long[maxSum + 1];
        dp[0] = 1;

        for (int i = 0; i < k; i++) {
            long[] next = new long[maxSum + 1];
            for (int s = 0; s <= maxSum; s++) {
                if (dp[s] == 0) continue;
                for (int d = 0; d <= 9; d++) {
                    next[s + d] += dp[s];
                }
            }
            dp = next;
        }

        long result = 0;
        for (int s = 0; s <= maxSum; s++) {
            result += dp[s] * dp[s];
        }

        System.out.println(result);
    }
}
