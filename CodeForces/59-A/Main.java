
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        // greater equal to equal no of lower case to upper case
        char arr[] = new char[s.length()];
        int uC = 0, lC = 0;
        for (char ch : s.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                lC++;
            } else {
                uC++;
            }
        }
        if (lC >= uC) {
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) >= 'A' && s.charAt(i) <= 'Z') {
                    arr[i] = (char) (s.charAt(i) + 32);
                } else {
                    arr[i] = s.charAt(i);
                }
            }
        } else {
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z') {
                    arr[i] = (char) (s.charAt(i) - 32);
                } else {
                    arr[i] = s.charAt(i);
                }
            }

        }
        System.out.println(new String(arr));
    }
}
