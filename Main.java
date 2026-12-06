import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] items = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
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
            } else if (choice.equals("3") || choice.equals("4") || choice.equals("5")) {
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
}