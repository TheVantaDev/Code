
import java.util.Scanner;

public class Main {

    static boolean f(long n) {

        if (n == 0) {
            return false;
        }

        while (n > 0) {
            long rem = n % 10;

            if (rem != 4 && rem != 7) {
                return false;
            }

            n /= 10;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long input = sc.nextLong();

        int count = 0;

        while (input > 0) {
            long rem = input % 10;

            if (rem == 4 || rem == 7) {
                count++;
            }

            input /= 10;
        }

        if (f(count)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
