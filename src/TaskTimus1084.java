import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;

public class TaskTimus1084 {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] p = br.readLine().trim().split("\\s+");

        double a = Double.parseDouble(p[0]);
        double r = Double.parseDouble(p[1]);

        double h = a / 2.0;
        double res;

        if (r <= h) {
            res = Math.PI * r * r;
        }
        else if (r >= h * Math.sqrt(2)) {
            res = a * a;
        }
        else {
            double x0 = Math.sqrt(r * r - h * h);

            double Fh =
                    (h / 2.0) * Math.sqrt(r * r - h * h)
                            + (r * r / 2.0) * Math.asin(h / r);

            double Fx0 =
                    (x0 / 2.0) * h
                            + (r * r / 2.0) * Math.asin(x0 / r);

            double quarter = h * x0 + (Fh - Fx0);
            res = 4.0 * quarter;
        }

        System.out.printf("%.3f%n", res);
    }
}
