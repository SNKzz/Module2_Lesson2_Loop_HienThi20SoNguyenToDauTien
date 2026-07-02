import java.util.Scanner;

public class App {
 public static boolean check_prime(int number) {
        if (number == 2) {
            return true;
        } else {
            for (int i = 2; i <= Math.sqrt(number); i++) {
                if (number % i == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        int count = 0;
        int step = 2;

        while (true) {
            System.out.print("Input the quantity of Prime number you want to show: ");
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("=> Invalid input");
            }
        }
        if (choice < 1) {
            System.out.println("=> Cant excute this require !!");
        } else {
            while (count < choice) {
                if (check_prime(step)) {
                    System.out.println(step);
                    step++;
                    count++;

                } else {
                    step++;
                }
            }
        }

    }
}
