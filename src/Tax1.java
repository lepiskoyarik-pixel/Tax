import java.util.Scanner;



public  class Tax1 {

    public static void main(String[] args) {
        // Ставки податку
        double firstTaxGroupRate = 2.5;
        double secondTaxGroupRate = 4.3;
        double thirdTaxGroupRate = 6.7;

        // Межі податкових груп
        double firstTaxGroupLimit = 10000;
        double secondTaxGroupLimit = 25000;
        double oneHundred = 100;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter tax group rate: ");
        double amount = input.nextDouble();

        double resolvedRate;

        if (amount <= firstTaxGroupLimit) {
            resolvedRate = firstTaxGroupRate;
        } else if (amount <= secondTaxGroupLimit) {
            resolvedRate = secondTaxGroupRate;
        } else {
            resolvedRate = thirdTaxGroupRate;
        }

        double taxAmount = (amount * resolvedRate) / oneHundred;
        System.out.printf("Tax Amount: %.2f" , taxAmount);


    }
}