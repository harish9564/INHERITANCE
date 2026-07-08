class Bank {
    void amt(int amount){
        System.out.println("Withdraw Amount: " + amount);
    }
    void amt(int amount, String Acctype) {
        System.out.println("Withdraw Amount: " + amount + ", Account Type: " + Acctype);
    }
}

public class ATM {
    public static void main(String[] args) {
        Bank com = new Bank();
        com.amt(25000);
        com.amt(30000, "Savings");
    }
}