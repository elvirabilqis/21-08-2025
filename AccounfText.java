public class AccounfText {
    public static void main(String[] args) {
        SavingsAccount account1 = new SavingsAccount();
        account1.name = "Ara";
        account1.balance = 1000;
        account1.deposit (1000);
        account1.displayCustomer();

        SavingsAccount account2 = new SavingsAccount();
        account2.name = "Radit";
        account2.balance = 9000.;
        account2.deposit (2000);
        account2.displayCustomer();

        SavingsAccount account3 = new SavingsAccount();
        account3.name = "Haechan";
        account3.balance = 5000.0;
        account3.deposit(3000);
        account3.displayCustomer();
    }

     
    }

