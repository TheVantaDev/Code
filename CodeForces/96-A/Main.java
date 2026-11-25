
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int cnt0 = 0;
        int cnt1 = 0;
        for (int i = 1; i < s.length(); i++) {
            if (cnt0 >= 7) {
                System.out.println("YES");
                break;
            }
            if (s.charAt(i - 1) == '0' && s.charAt(i) == '0') {
                cnt0++;
            } else {
                cnt0 = 0;
            }
        }
        for (int i = 1; i < s.length(); i++) {
            if (cnt1 >= 7) {
                System.out.println("YES");
                break;
            }
            if (s.charAt(i - 1) == '1' && s.charAt(i) == '1') {
                cnt1++;
            } else {
                cnt1 = 0;
            }
        }
        if (cnt1 == 0 && cnt0 == 0) {
            System.out.println("NO");
        }

    }
}
