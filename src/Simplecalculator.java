import java.util.Scanner;

public class Simplecalculator {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the first number: ");
            float firstNumberTsitarenka = scanner.nextFloat();
            
            System.out.print("Enter the second number: ");
            float secondNumberTsitarenka = scanner.nextFloat();
            
            
            float sum = firstNumberTsitarenka + secondNumberTsitarenka;
            float difference = firstNumberTsitarenka - secondNumberTsitarenka;
            float product = firstNumberTsitarenka* secondNumberTsitarenka;
            Float quotient = null;
            
            if (secondNumberTsitarenka != 0) {
                quotient = firstNumberTsitarenka / secondNumberTsitarenka;
            }
            
            sum = Math.round(sum * 100f) / 100f;
            difference = Math.round(difference * 100f) / 100f;
            product = Math.round(product * 100f) / 100f;
            if (quotient != null) {
                quotient = Math.round(quotient * 100f) / 100f;
            }
            
            
            System.out.println("\nResults:");
            System.out.println("Sum: " + sum);
            System.out.println("Difference: " + difference);
            System.out.println("Product: " + product);
            
            if (quotient != null) {
                System.out.println("Quotient: " + quotient);
            } else {
                System.out.println(" Division by zero is not allowed.");
            }
        }
    }
}

    

