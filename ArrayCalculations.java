import java.util.Arrays;
import java.util.Scanner;

public class ArrayCalculations {

    
    static int calculateSum(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    
    static double calculateAverage(int[] arr) {
        if (arr.length == 0) return 0;

        return (double) calculateSum(arr) / arr.length;
    }


    static int findLargest(int[] arr) {
        int largest = arr[0];

        for (int num : arr) {
            if (num > largest) {
                largest = num;
            }
        }
        return largest;
    }

    
    static int findSmallest(int[] arr) {
        int smallest = arr[0];

        for (int num : arr) {
            if (num < smallest) {
                smallest = num;
            }
        }
        return smallest;
    }

    
    static int[] sortArray(int[] arr) {
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        return sorted;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid array size!");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        System.out.println("\n--------- RESULTS ---------");

        if (n == 0) {
            System.out.println("Array is empty!");
            System.out.printf("%-15s : %d%n", "Sum", 0);
            System.out.printf("%-15s : %.2f%n", "Average", 0.0);
            System.out.printf("%-15s : %s%n", "Largest", "N/A");
            System.out.printf("%-15s : %s%n", "Smallest", "N/A");
            System.out.printf("%-15s : %s%n", "Sorted Values", "[]");
        } else {
            System.out.printf("%-15s : %d%n",
                    "Sum", calculateSum(arr));

            System.out.printf("%-15s : %.2f%n",
                    "Average", calculateAverage(arr));

            System.out.printf("%-15s : %d%n",
                    "Largest", findLargest(arr));

            System.out.printf("%-15s : %d%n",
                    "Smallest", findSmallest(arr));

            System.out.printf("%-15s : %s%n",
                    "Sorted Values", Arrays.toString(sortArray(arr)));
        }

        sc.close();
    }
}

