import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample exchange rates (1 unit of base currency)
        double usdToInr = 83.0;
        double eurToInr = 89.0;

        System.out.println("===== Currency Converter =====");
        System.out.println("1. USD to INR");
        System.out.println("2. EUR to INR");
        System.out.println("3. INR to USD");
        System.out.println("4. INR to EUR");
        System.out.print("Choose conversion option: ");
        int choice = sc.nextInt();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        double result = 0;

        switch (choice) {
            case 1: result = amount * usdToInr; break;
            case 2: result = amount * eurToInr; break;
            case 3: result = amount / usdToInr; break;
            case 4: result = amount / eurToInr; break;
            default: System.out.println("Invalid choice!"); return;
        }

        System.out.println("Converted Amount: " + result);
        sc.close();
    }
}
