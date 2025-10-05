import java.util.Scanner;

// Abstract class (common for all branches)
abstract class HeadBranch {
    private String name;
    private String bankId;
    private double balance;

    public HeadBranch(String name, String bankId, double balance) {
        this.name = name;
        this.bankId = bankId;
        this.balance = balance;
    }

    // Abstract methods (must be implemented by child classes)
    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);

    // Getters
    public String getName() {
        return name;
    }

    public String getBankId() {
        return bankId;
    }

    public double getBalance() {
        return balance;
    }

    // Setter for balance (protected → only child can use)
    protected void setBalance(double balance) {
        this.balance = balance;
    }
}

// Branch: Mothijheel
class Mothijheel extends HeadBranch {
    public Mothijheel(String name, String bankId, double balance) {
        super(name, bankId, balance);
    }

    @Override
    public void deposit(double amount) {
        setBalance(getBalance() + amount);
        System.out.println("Deposited " + amount + " in Mothijheel. New Balance: " + getBalance());
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance()) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrew " + amount + " from Mothijheel. New Balance: " + getBalance());
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
}

// Branch: Mohakhali
class Mohakhali extends HeadBranch {
    public Mohakhali(String name, String bankId, double balance) {
        super(name, bankId, balance);
    }

    @Override
    public void deposit(double amount) {
        setBalance(getBalance() + amount);
        System.out.println("Deposited " + amount + " in Mohakhali. New Balance: " + getBalance());
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance()) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrew " + amount + " from Mohakhali. New Balance: " + getBalance());
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
}

// Branch: Gulshan
class Gulshan extends HeadBranch {
    public Gulshan(String name, String bankId, double balance) {
        super(name, bankId, balance);
    }

    @Override
    public void deposit(double amount) {
        setBalance(getBalance() + amount);
        System.out.println("Deposited " + amount + " in Gulshan. New Balance: " + getBalance());
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance()) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrew " + amount + " from Gulshan. New Balance: " + getBalance());
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
}

// Branch: Uttara
class Uttara extends HeadBranch {
    public Uttara(String name, String bankId, double balance) {
        super(name, bankId, balance);
    }

    @Override
    public void deposit(double amount) {
        setBalance(getBalance() + amount);
        System.out.println("Deposited " + amount + " in Uttara. New Balance: " + getBalance());
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance()) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrew " + amount + " from Uttara. New Balance: " + getBalance());
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
}

// Branch: Tejgao
class Tejgao extends HeadBranch {
    public Tejgao(String name, String bankId, double balance) {
        super(name, bankId, balance);
    }

    @Override
    public void deposit(double amount) {
        setBalance(getBalance() + amount);
        System.out.println("Deposited " + amount + " in Tejgao. New Balance: " + getBalance());
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance()) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrew " + amount + " from Tejgao. New Balance: " + getBalance());
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
}

// Main class
public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nHello, welcome to our Bank");
            System.out.println("Please select your branch:");
            System.out.println("1. Mothijheel");
            System.out.println("2. Mohakhali");
            System.out.println("3. Gulshan");
            System.out.println("4. Uttara");
            System.out.println("5. Tejgao");

            int n = sc.nextInt();
            sc.nextLine(); // clear buffer

            System.out.println("Enter the owner name :");
            String name = sc.nextLine();
            System.out.println("Enter the owner BankId :");
            String bankId = sc.nextLine();
            System.out.println("Enter the current balance:");
            double balance = sc.nextDouble();

            // Polymorphism: HeadBranch reference, but child object
            HeadBranch account = null;

            switch (n) {
                case 1:
                    account = new Mothijheel(name, bankId, balance);
                    break;
                case 2:
                    account = new Mohakhali(name, bankId, balance);
                    break;
                case 3:
                    account = new Gulshan(name, bankId, balance);
                    break;
                case 4:
                    account = new Uttara(name, bankId, balance);
                    break;
                case 5:
                    account = new Tejgao(name, bankId, balance);
                    break;
                default:
                    System.out.println("Invalid branch choice!");
            }

            if (account != null) {
                System.out.println("Account created for " + account.getName() + " | Balance: " + account.getBalance());

                System.out.println("1. Deposit\n2. Withdraw");
                int choice = sc.nextInt();

                if (choice == 1) {
                    System.out.print("Enter deposit amount: ");
                    double amt = sc.nextDouble();
                    account.deposit(amt);
                } else if (choice == 2) {
                    System.out.print("Enter withdraw amount: ");
                    double amt = sc.nextDouble();
                    account.withdraw(amt);
                } else {
                    System.out.println("Invalid transaction choice!");
                }
            }
        }
    }
}
