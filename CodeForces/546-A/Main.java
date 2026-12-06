
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // k n w
        Scanner sc = new Scanner(System.in);
        long k = sc.nextLong();
        long n = sc.nextLong();
        long w = sc.nextLong();
        long ans = 0;
        for (int i = 1; i <= w; i++) {
            ans += i * k;
        }
        System.out.println(Math.max(0, ans - n));

    }
}
