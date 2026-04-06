public class CurrentAccount extends Account {


        public CurrentAccount(double balance, double interestRate) {
            super(balance, interestRate);
        }

        // Overriding calculateInterest method
        @Override
        public double calculateInterest() {
            System.out.println("Calculating Current Account Interest...");
            return balance * interestRate / 100;
        }

        // Overriding addInterest method
        @Override
        public void addInterest() {
            double interest = calculateInterest();
            balance += interest;
            System.out.println("Current Account Interest added: " + interest);
        }
    }

