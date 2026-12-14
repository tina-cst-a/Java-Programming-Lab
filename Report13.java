import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int count = 0;

        if (num == 0) {
            count = 1;
        } else {
            int temp = Math.abs(num);
            while (temp > 0) {
                temp /= 10;
                count++;
            }
        }

        System.out.println("Total digits: " + count);
        sc.close();
    }
}
