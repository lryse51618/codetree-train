import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        

        for(int i = 0; i < 20; i++){
            int n = sc.nextInt();

            //문자열이 정수보다 길 때
            if(s.length() > n){
                s = s.substring(0,n) + s.substring(n+1);
                System.out.println(s);

                if(s.length() == 1) break;

            }

            //정수가 더 길때
            else{
                s = s.substring(0,s.length()-1);
                System.out.println(s);

                if(s.length() == 1) break;
            }




        }
        // Please write your code here.
    }
}