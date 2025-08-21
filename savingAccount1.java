import java.util.jar.Attributes.Name;

public class savingAccount1 {
    double saldo ;
    double bunga = 0.03;
    String name;
    public double interestRate;
    public double balance;
    public void displayCostumer(){
        System.out.println("Costumer Name: " + name);
        System.out.println("Costumer balance: " + balance);
        System.out.println("Costumer interest rate: " +interestRate);
        System.out.println("interest earned: " + (balance * interestRate));
        System.out.println("-------------------------------");
        System.out.println("Total Balance After Interest: " + (balance + (balance * interestRate)));
        System.out.println("-------------------------------");
        System.out.println("Thank you for using our service.");
    }

    //method to calculate monthly interest
    public double calculateMonthlyInterest() {
        double intesrest = balance * interestRate / 12;
        return intesrest
    }

