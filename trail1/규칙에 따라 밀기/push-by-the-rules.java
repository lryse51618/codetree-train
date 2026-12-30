import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        String p = sc.next();
        int slen = s.length();
        int plen = p.length();

        for(int i = 0; i < plen; i++){

           if(p.charAt(i) == 'L') s = s.substring(1) + s.substring(0,1);

           else if(p.charAt(i) == 'R')s = s.substring(slen-1) + s.substring(0,slen-1);
        }

        System.out.print(s);
        // Please write your code here.
    }
}