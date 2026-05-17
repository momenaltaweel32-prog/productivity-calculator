/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
import java.util.Scanner;

public class ProductivityAnalyzer {

    static double workHours = 0;
    static double studyHours = 0;
    static double wastedHours = 0;

    public static void addData(Scanner scanner) {
        System.out.print("Enter work hours: ");
        workHours = scanner.nextDouble();

        System.out.print("Enter study hours: ");
        studyHours = scanner.nextDouble();

        System.out.print("Enter wasted hours: ");
        wastedHours = scanner.nextDouble();

        System.out.println("Data recorded successfully!\n");
    }

    public static void showReport() {
        double totalTime = workHours + studyHours + wastedHours;

        if (totalTime == 0) {
            System.out.println("No data available.\n");
            return;
        }

        double productiveTime = workHours + studyHours;
        double productivityRate = (productiveTime / totalTime) * 100;

        System.out.println("==== Productivity Report ====");
        System.out.println("Work Hours: " + workHours);
        System.out.println("Study Hours: " + studyHours);
        System.out.println("Wasted Hours: " + wastedHours);
        System.out.println("------------------------------");
        System.out.println("Total Hours: " + totalTime);
        System.out.printf("Productivity Rate: %.2f%%\n\n", productivityRate);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("==== Productivity Analyzer ====");
            System.out.println("1. Add Daily Data");
            System.out.println("2. Show Report");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> addData(scanner);
                case 2 -> showReport();
                case 3 -> {
                    System.out.println("Stay productive 😉");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid choice!\n");
            }
        }
    }
}
