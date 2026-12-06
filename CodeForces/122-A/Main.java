
import java.util.*;

public class Main {

    class Main1 {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();

            int[] lucky = {4, 7, 44, 47, 74, 77, 444, 447, 474, 477,
                744, 747, 774, 777};

            for (int l : lucky) {
                if (n % l == 0) {
                    System.out.println("YES");
                    return;
                }
            }
            System.out.println("NO");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // if divisible by 4 and 7 evenly
        // or only contains 4 and 7 
        if (f(n)) {
            System.out.println("YES");
        } else {
            if (n % 7 == 0 || n % 4 == 0) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }

    }

    static boolean f(int n) {
        while (n > 0) {
            int rem = n % 10;
            if (rem != 4 && rem != 7) {
                return false;
            }
            n = n / 10;
        }
        return true;
    }
}
