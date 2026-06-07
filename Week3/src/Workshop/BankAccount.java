package Workshop;

class BankAccount {
    String acNumber, acHolderName, acHolderAddress;
    double balance;

    BankAccount(String acNumber, double balance, String acHolderName, String acHolderAddress) {
        this.acNumber = acNumber;
        this.balance = balance;
        this.acHolderName = acHolderName;
        this.acHolderAddress = acHolderAddress;
    }

    void displayDetails() {
        System.out.println("Account Number: " + acNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Account Holder Name: " + acHolderName);
        System.out.println("Account Holder Address: " + acHolderAddress);
    }

    void depositMoney(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
        System.out.println("Current Balance: " + balance);
    }

    void withdrawMoney(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
        System.out.println("Current Balance: " + balance);
    }

    public static void main(String[] args) {

        BankAccount account1 = new BankAccount("1234567", 5000.0, "Aashutosh", "Kathmandu");

        account1.displayDetails();
        account1.depositMoney(2000);
        account1.withdrawMoney(3000);
    }
}