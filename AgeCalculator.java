import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Age Calculator (With Next Birthday) ===");
        System.out.print("Enter your birth date (YYYY-MM-DD): ");
        String input = scanner.nextLine();

        LocalDate birthDate = LocalDate.parse(input);
        LocalDate currentDate = LocalDate.now();

        Period age = Period.between(birthDate, currentDate);

        LocalDate nextBirthday = birthDate.withYear(currentDate.getYear());
        if (nextBirthday.isBefore(currentDate)) {
            nextBirthday = nextBirthday.plusYears(1);
        }
        long daysUntilBirthday = ChronoUnit.DAYS.between(currentDate, nextBirthday);

        System.out.println("Your Age: " + age.getYears() + " years, "
                + age.getMonths() + " months, and " + age.getDays() + " days.");
        System.out.println("Days until next birthday: " + daysUntilBirthday + " days");

        scanner.close();
    }
}