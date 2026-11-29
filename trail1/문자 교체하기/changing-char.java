import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.next() , s2 = sc.next();

        char[] arr = s2.toCharArray();

       arr[0] = s1.charAt(0);
       arr[1] = s1.charAt(1);

        
        for(int i = 0; i < s2.length(); i++){
            System.out.print(arr[i]);
        }
          // Please write your code here.
    }
}