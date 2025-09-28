import java.util.Scanner;

public class numberoperations {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];

        System.out.println("Enter 5 different numbers:");

        for (int i = 0; i < 5; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        sortAndFind(numbers);
    }

    //  2. Method to sort, find second highest & second lowest
    public static void sortAndFind(int[] arr) {
        // Bubble sort implementation
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
            }
        }

        System.out.println("\nSorted array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        // Second lowest = index 1, Second highest = index length-2
        System.out.println("\nSecond lowest number: " + arr[1]);
        System.out.println("Second highest number: " + arr[arr.length - 2]);
    }
}
}
