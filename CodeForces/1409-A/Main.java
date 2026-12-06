
import java.util.Scanner;

public class Main {

    public static void main(String[] main) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {

            long a = sc.nextLong();
            long b = sc.nextLong();
            long diff = Math.abs(a - b);
            long moves = (diff + 9) / 10;

            System.out.println(moves);
        }
    }
}
