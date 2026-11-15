public class BankAccount {
    private int accountId;
    private String ownerName;
    private double balance;
    private boolean isActive;
    private static int nextId = 1000;
    private static int totalAccount = 0;


    public BankAccount(String ownerName){
        this(ownerName, 0);
    }

    public BankAccount(String ownerName, double initialBalance){
        this.ownerName = ownerName;
        this.accountId = nextId;
        nextId++;
        if (initialBalance < 0) {
            this.balance = 0;
        } else {
            this.balance = initialBalance;
        }
        this.isActive = true;
    }

    public static int getTotalAccounts(){
        return totalAccount;
    }

    public static boolean isValidAmount(double amount){
        return amount > 0;
    }

    public static int getNextAccountId(){
        return nextId;
    }

    public boolean deposit(double amount){
        if(this.isActive && isValidAmount(amount)){
            this.balance += amount;
            return true;
        }
        return false;
    }

    public boolean withdraw(double amount){
        if(this.isActive && isValidAmount(amount)){
            if(amount <= this.balance){
                this.balance -= amount;
                return true;
            }
            else{
                this.balance = 0;
                return true;
            }
        }
        else return false;
    }

    public boolean transferTo(BankAccount destination, double amount){
        if(this.accountId != destination.accountId &&
                this.isActive && destination.isActive && isValidAmount(amount)){
            if(this.balance >= amount){
                destination.balance += amount;
                this.balance -= amount;
                return true;
            }
            else return false;
        }
        else return false;
    }

    public boolean closeAccount(){
        if(this.isActive && this.balance == 0){
            this.isActive = false;
            return true;
        }
        return false;
    }

    public String getAccountInfo(){
        String str = "Id: " + this.accountId + "\nName: " + this.ownerName
                + "\nBalance: " + this.balance + "\nIs active: " + this.isActive;
        return str;
    }

    public int getAccountId(){
        return this.accountId;
    }
    public String getOwnerName(){
        return this.ownerName;
    }
    public double getBalance(){
        return this.balance;
    }
    public boolean getIsActive(){
        return this.isActive;
    }

    public boolean setOwnerName(String ownerName){
        if(ownerName != null && !ownerName.equals("")){
            this.ownerName = ownerName;
            return true;
        }
        return false;
    }
}
