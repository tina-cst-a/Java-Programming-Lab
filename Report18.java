import java.util.Scanner;

public class SearchInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {15, 28, 34, 42, 50};
        
        System.out.print("Enter number to search: ");
        int target = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println(target + " found at index " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println(target + " not found in the array.");
        }
        sc.close();
    }
}
