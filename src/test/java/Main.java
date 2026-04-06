public class Main {

        public static void main(String[] args) {

            SavingsAccount sa = new SavingsAccount(10000, 5);
            sa.addInterest();
            sa.displayBalance();

            System.out.println();

            CurrentAccount ca = new CurrentAccount(20000, 3);
            ca.addInterest();
            ca.displayBalance();
        }
    }

