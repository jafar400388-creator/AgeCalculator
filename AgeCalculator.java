import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Age Calculator (v1.0) ===");
        System.out.print("Enter your birth date (YYYY-MM-DD): ");
        String input = scanner.nextLine();

        LocalDate birthDate = LocalDate.parse(input);
        LocalDate currentDate = LocalDate.now();

        Period age = Period.between(birthDate, currentDate);

        System.out.println("Your Age: " + age.getYears() + " years, " 
                + age.getMonths() + " months, and " + age.getDays() + " days.");

        scanner.close();
    }
}