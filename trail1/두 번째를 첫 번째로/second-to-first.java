import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        char[] arr = s.toCharArray();
        char c = arr[1];
        char p = arr[0];

        for(int i = 0; i < s.length(); i++){
            if(arr[i] == c) arr[i] = p;
        }

        for(int i = 0; i < s.length(); i++){
            System.out.print(arr[i]);
        }
        // Please write your code here.
    }
}