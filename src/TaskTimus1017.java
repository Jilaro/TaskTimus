import java.io.BufferedReader;
import java.io.InputStreamReader;

public class TaskTimus1017 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine().trim());

        long[] dp = new long[N + 1];
        dp[0] = 1;

        for (int k = 1; k <= N; k++) {
            for (int s = N; s >= k; s--) {
                dp[s] += dp[s - k];
            }
        }

        long result = dp[N] - 1;
        System.out.println(result);
    }
}
