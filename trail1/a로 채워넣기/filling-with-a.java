import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String u = sc.next();
        char[] arr = u.toCharArray();
        int len = u.length();

        arr[1] = 'a';
        arr[len-2] = 'a';

        for(int i = 0; i < len ; i++){

            System.out.print(arr[i]);


        }
        // Please write your code here.
    }
}