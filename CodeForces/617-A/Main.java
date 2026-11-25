
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int ans = 0;
        // 1 2 3 4 5 steps is only there for elephant to go
        // so greedy approach would be better that 
        int add = x / 5;
        ans += add;
        if (x % 5 != 0) {
            ans++;
        }
        System.out.println(
                ans
        );

    }
}
