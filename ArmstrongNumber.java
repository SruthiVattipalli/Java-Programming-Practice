import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int original = n;
        int temp = n;
        int digits = 0;
        int sum = 0;

        if (n >= 0) {
            do {
                digits++;
                temp /= 10;
            } while (temp != 0);

            temp = n;

            while (temp > 0) {
                int digit = temp % 10;
                int power = 1;

                for (int i = 1; i <= digits; i++) {
                    power *= digit;
                }

                sum += power;
                temp /= 10;
            }
        }

        if (n >= 0 && sum == original) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }

        sc.close();
    }
}
