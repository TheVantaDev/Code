
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        int run = 1;
        boolean dangerous = false;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                run++;
            } else {
                run = 1;
            }

            if (run >= 7) {
                dangerous = true;
                break;
            }
        }

        System.out.println(dangerous ? "YES" : "NO");
    }
}
