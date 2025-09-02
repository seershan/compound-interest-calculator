import java.util.Scanner;

public class compound_interest_calc_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double principal;
        double rate;
        int timesCompound;
        int years;
        double amount;
        char symbol;

        System.out.print("Enter the principal amount: ");
        principal = sc.nextDouble();

        System.out.print("Enter the interest rate (in %): ");
        rate = sc.nextDouble() / 100;

        System.out.print("Enter the # of times compounds per year: ");
        timesCompound = sc.nextInt();

        System.out.print("Enter the # of years: ");
        years =  sc.nextInt();

        System.out.print("Type R for Rupees ₹ and D Dollars $: ");
        symbol = sc.next().charAt(0);

        amount = principal * Math.pow(1+rate/timesCompound, timesCompound * years);

        if (symbol == 'R' || symbol == 'r'){
            System.out.printf("The amount after %d years is ₹%.2f", years, amount);
        }
        else if (symbol == 'D' || symbol == 'd'){
            System.out.printf("The amount after %d years is $%.2f", years, amount);
        }
        else {
            System.out.print("Enter a valid Symbol.");
        }
        sc.close();
    }
}
