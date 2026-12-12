import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("Task3/duomenys.txt");
        if (!file.exists()) {
            file = new File("duomenys.txt");
        }
        if (!file.exists()) {
            file = new File("data.txt");
        }

        Scanner input = new Scanner(file);
        int n = input.nextInt();
        int count = 0;

        for (int i = 0; i < n; i++) {
            int temperature = input.nextInt();
            if (temperature < 0) {
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No negative temperatures recorded");
        } else {
            System.out.println(count);
        }
        input.close();
    }
}
