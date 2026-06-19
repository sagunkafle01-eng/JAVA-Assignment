package week4;
class BankAccount {

    private String accNo;
    private double balance;

    BankAccount(String accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    String getAccNo() {
        return accNo;
    }

    double getBalance() {
        return balance;
    }

    void setBalance(double balance) {
        this.balance = balance;
    }

    void deposit(double amt) {
        balance = balance + amt;
        System.out.println("Deposit: " + amt);
    }

    void withdraw(double amt) {
        if (amt > balance) {
            System.out.println("Not enough balance");
        } else {
            balance = balance - amt;
            System.out.println("Withdraw: " + amt);
        }
    }
}

class SavingsAccount extends BankAccount {

    double rate;

    SavingsAccount(String accNo, double balance, double rate) {
        super(accNo, balance);
        this.rate = rate;
    }

    void addInterest() {
        double interest = getBalance() * rate / 100;
        setBalance(getBalance() + interest);
        System.out.println("Interest Added: " + interest);
    }

    @Override
    void withdraw(double amt) {
        if (getBalance() - amt < 1000) {
            System.out.println("Minimum balance should be 1000");
        } else {
            setBalance(getBalance() - amt);
            System.out.println("Withdraw: " + amt);
        }
    }
}

public class BankSystem {

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount("A101", 5000);

        System.out.println("Account No: " + b1.getAccNo());
        System.out.println("Balance: " + b1.getBalance());

        b1.deposit(2000);
        b1.withdraw(1000);

        System.out.println("Balance: " + b1.getBalance());

        System.out.println();

        SavingsAccount s1 = new SavingsAccount("S101", 10000, 5);

        System.out.println("Account No: " + s1.getAccNo());
        System.out.println("Balance: " + s1.getBalance());

        s1.addInterest();
        s1.withdraw(3000);

        System.out.println("Final Balance: " + s1.getBalance());
    }
}