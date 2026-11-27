
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // 1st condn would be multiplication of all 
        // 2nd first sum 1 and 2 * 3
        // 3rd 1 * 2 + 3
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int ans1 = a * b * c;
        int ans2 = (a + b) * c;
        int ans3 = a * (b + c);
        int ans4 = a + b + c;
        System.out.println(Math.max(ans1, Math.max(ans2, Math.max(ans3, ans4))));

    }
}
