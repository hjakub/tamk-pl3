import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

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

            String choice = scanner.nextLine().trim();
            if (choice.equalsIgnoreCase("q")) {
                break;
            } else if (choice.equals("1") || choice.equals("2") || choice.equals("3") || choice.equals("4") || choice.equals("5")) {
                System.out.println("Choice " + choice + " not implemented.");
                System.out.println();
            } else {
                System.out.println("Choice is invalid. Choose between 1-5.");
                System.out.println();
            }
        }

        scanner.close();
    }
}