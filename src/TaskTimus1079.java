import java.io.*;

public class TaskTimus1079 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        String s;
        while ((s = br.readLine()) != null) {
            s = s.trim();
            if (s.isEmpty()) continue;
            int n = Integer.parseInt(s);
            if (n == 0) break;

            int[] a = new int[n + 1];
            a[0] = 0;
            if (n >= 1) a[1] = 1;
            int max = (n >= 1) ? 1 : 0;

            for (int i = 2; i <= n; i++) {
                if ((i & 1) == 0) {
                    a[i] = a[i / 2];
                } else {
                    int k = i / 2;
                    a[i] = a[k] + a[k + 1];
                }
                if (a[i] > max) max = a[i];
            }

            out.append(max).append('\n');
        }
        System.out.print(out.toString());
    }
}
