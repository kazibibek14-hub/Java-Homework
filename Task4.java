import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("Task4/duomenys.txt");
        if (!file.exists()) {
            file = new File("duomenys.txt");
        }
        Scanner input = new Scanner(file);
        int n = input.nextInt();
        int count = 0;

        if (n > 0) {
            int previous = input.nextInt();
            for (int i = 1; i < n; i++) {
                int current = input.nextInt();
                if (current < previous) {
                    count++;
                }
                previous = current;
            }
        }

        System.out.println(count);
        input.close();
    }
}
