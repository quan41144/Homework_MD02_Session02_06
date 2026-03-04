import java.lang.Math;
import java.util.Scanner;

public class hwss0206 {
    private static void sum_ans(int n) {
        String n1 = Integer.toString(n);
        int cnt = n1.length();
        long sum = 0;
        int s = n;
        while (s>0) {
            sum += (long) Math.pow((s%10), cnt);
            s = s/10;
        }
        if (sum == n) {
            System.out.print(n + " ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =  sc.nextInt();
        for (int i = 0; i <= n; i++) {
            sum_ans(i);
        }
    }
}
