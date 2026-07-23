import java.util.Scanner;

public class AllPairs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input the size of the array
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Input array elements
        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Print all possible pairs
        System.out.println("All possible pairs are:");
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                System.out.println(arr[i] + " " + arr[j]);
            }
        }

        sc.close();
    }
}
Sample Input
Enter the size of the array: 5
Enter the array elements:
10 20 30 40 50
Sample Output
All possible pairs are:
10 20
10 30
10 40
10 50
20 30
20 40
20 50
30 40
30 50
40 50