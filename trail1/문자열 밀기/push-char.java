import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        s = s.substring(1) + s.substring(0,1);

        System.out.print(s);

    }
}