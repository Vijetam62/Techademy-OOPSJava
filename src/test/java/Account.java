public class Account {
        protected double balance;
        protected double interestRate;

        // Constructor
        public Account(double balance, double interestRate) {
            this.balance = balance;
            this.interestRate = interestRate;
        }

        // Method to calculate interest
        public double calculateInterest() {
            return balance * interestRate / 100;
        }

        // Method to add interest to balance
        public void addInterest() {
            double interest = calculateInterest();
            balance += interest;
            System.out.println("Interest added: " + interest);
        }

        public void displayBalance() {
            System.out.println("Balance: " + balance);
        }
    }

