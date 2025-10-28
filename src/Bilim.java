import java.util.Scanner;

public class Bilim {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("vedite chislo: ");
       // Scanner sc = new Scanner(System.in);
        int ans = 1;
        for (int i = 1; i <= 10; i=i+2) {
            ans = ans * i;

            System.out.println(ans);
            System.out.println("kaysy san"+i);
            Thread.sleep(1000);
        }

    }
}
