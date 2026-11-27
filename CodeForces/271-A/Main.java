
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static boolean hasDistinctDigits(int number) {
        Set<Integer> digits = new HashSet<>();
        number = Math.abs(number); // handle negative numbers

        while (number > 0) {
            if (!digits.add(number % 10)) {
                return false;
            }
            number /= 10;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int y = sc.nextInt();
        for (int i = y + 1; i <= 9999 ;i++) {
            if (hasDistinctDigits(i)) {
                System.out.println(i);
                break;
            }
        }

    }
}
