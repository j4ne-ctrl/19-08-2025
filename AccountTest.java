public class AccountTest {
    public static void main(String[] args) {
        SavingsAccount sa0001 = new SavingsAccount();
        sa0001.balance = 1000;
        sa0001.name = "Jane";
        sa0001.interestRate = 0.02;
        sa0001.displayCustomer();

        System.out.println("");
        
        SavingsAccount sa0002 = new SavingsAccount();
        sa0002.balance = 2000;
        sa0002.name = "Jasmine";
        sa0002.displayCustomer();
    }
}
