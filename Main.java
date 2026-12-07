import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] items = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Menu of Searching and Sorting Testbed.");
            System.out.println();
            System.out.println("1)   Linear searching");
            System.out.println("2)   Binary searching");
            System.out.println("3)   O(n^2) type of sorting");
            System.out.println("4)   O(n*log(n)) type of sorting");
            System.out.println("5)   Sorting performance");
            System.out.println();
            System.out.println("q/Q) Quit");
            System.out.println();
            System.out.print("Your choice: ");

            String choice = sc.nextLine().trim();
            if (choice.equalsIgnoreCase("q")) {
                break;
            } else if (choice.equals("1")) {
                System.out.print("In the list are values 0, ..., 9; which value would you like to search with linear search? ");
                int chosenItem = Integer.parseInt(sc.nextLine().trim());
                boolean found = linearSearch(items, chosenItem);
                System.out.println(found ? "Found" : "Not found");
                System.out.println();
            } else if (choice.equals("2")) {
                System.out.print("In the list are values 0, ..., 9; which value would you like to search with binary search? ");
                int chosenItem = Integer.parseInt(sc.nextLine().trim());
                boolean found = binarySearch(items, chosenItem);
                System.out.println(found ? "Found" : "Not found");
                System.out.println();
            } else if (choice.equals("3")) {
                int[] numbers = generateRandArray(rand, 10, -100, 100);
                System.out.println("Data set before insertion sorting:");
                printArray(numbers);
                System.out.println();
                insertionSort(numbers);
                System.out.println("Data set after insertion sorting:");
                printArray(numbers);
                System.out.println();
            } else if (choice.equals("4")) {
                int[] numbers = generateRandArray(rand, 10, -100, 100);
                System.out.println("Data set before quicksort:");
                printArray(numbers);
                System.out.println();
                quickSort(numbers, 0, numbers.length - 1);
                System.out.println("Data set after quicksort:");
                printArray(numbers);
                System.out.println();
            } else if (choice.equals("5")) {
                System.out.println("Choice " + choice + " not implemented.");
                System.out.println();
            } else {
                System.out.println("Choice is invalid. You must choose between 1-5.");
                System.out.println();
            }
        }

        sc.close();
    }

    private static boolean linearSearch(int[] items, int chosenItem) {
        for (int item : items) {
            if (item == chosenItem) {
                return true;
            }
        }
        return false;
    }

    private static boolean binarySearch(int[] items, int chosenItem) {
        int left = 0;
        int right = items.length - 1;

        while (left <= right) {
            int center = left + (right - left) / 2;
            if (items[center] == chosenItem) {
                return true;
            } else if (items[center] < chosenItem) {
                left = center + 1;
            } else {
                right = center - 1;
            }
        }
        return false;
    }

    private static void printArray(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(numbers[i]);
        }
        System.out.println();
    }

    private static int[] generateRandArray(Random random, int size, int min, int max) {
        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            numbers[i] = random.nextInt(max - min + 1) + min;
        }
        return numbers;
    }

    private static void insertionSort(int[] numbers) {
        for (int i = 1; i < numbers.length; i++) {
            int current = numbers[i];
            int j = i - 1;

            while (j >= 0 && numbers[j] > current) {
                numbers[j + 1] = numbers[j];
                j--;
            }
            numbers[j + 1] = current;
        }
    }

    private static void quickSort(int[] numbers, int low, int high) {
        if (low >= high) {
            return;
        }

        int pivot = partition(numbers, low, high);
        quickSort(numbers, low, pivot - 1);
        quickSort(numbers, pivot + 1, high);
    }

    private static int partition(int[] numbers, int low, int high) {
        int pivot = numbers[high];
        int i = low - 1;

        for (int j = low; j <= high; j++) {
            if (numbers[j] < pivot) {
                i++;
                swap(numbers, i, j);
            }
        }

        swap(numbers, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] numbers, int i, int j) {
        int temp = numbers[i];
        numbers[i] = numbers[j];
        numbers[j] = temp;
    }
}