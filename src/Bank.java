public class Bank {
    private String bankName;
    private int bankCode;
    private BankAccount account1, account2;

    public Bank(String bankName, int bankCode){
        this.bankName = bankName;
        this.bankCode = bankCode;
    }

    public void setAccounts(BankAccount a, BankAccount b){
        this.account1 = a;
        this.account2 = b;
    }

    public double getTotalBalance(){
        double total = 0;
        if(this.account1 != null)
            total += this.account1.getBalance();
        if(this.account2 != null)
            total += this.account2.getBalance();
        return total;
    }

    public String getBankInfo(){
        String str = "Bank: " + this.bankName + "\nCode: " + this.bankCode;
        if(this.account1 != null)
            str += "\n" + this.account1.getAccountInfo();
        if(this.account2 != null)
            str += "\n" + this.account2.getAccountInfo();
        return str;
    }

    public String getBankName(){
        return this.bankName;
    }

    public int getBankCode(){
        return this.bankCode;
    }
}
