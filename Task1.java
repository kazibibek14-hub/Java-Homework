import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long p = input.nextLong();
        long s = input.nextLong();
        long m = input.nextLong();
        long k = 0;

        if (s < p && m <= 0) {
            System.out.println("Cannot save enough money");
        } else {
            while (s < p) {
                s += m;
                k++;
            }
            System.out.println("k = " + k);
        }
        input.close();
    }
}
