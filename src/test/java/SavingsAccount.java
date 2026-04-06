public class SavingsAccount extends Account {

        public SavingsAccount(double balance, double interestRate) {
            super(balance, interestRate);
        }

        // Overriding calculateInterest method
        @Override
        public double calculateInterest() {
            System.out.println("Calculating Savings Account Interest...");
            return balance * interestRate / 100;
        }

        // Overriding addInterest method
        @Override
        public void addInterest() {
            double interest = calculateInterest();
            balance += interest;
            System.out.println("Savings Account Interest added: " + interest);
        }
    }

