package exception1;

public class Account {
    protected double balance;

    public Account(double init) {
        this.balance = init;
    }

    public double getBalance() {
        System.out.println("您的余额为" + balance);
        return balance;
    }

    public void deposit(double amt) {
        balance += amt;
        System.out.println("您存入" + amt + ",您的余额为" +balance );
    }

    public void withdraw(double amt) throws OverdraftException {
        if (balance < amt) {
            throw new OverdraftException("余额不足",amt-balance);
        }
        System.out.println("您取出" + amt + ",您的余额为" + (balance - amt));
    }

    public static void main(String[] args) throws OverdraftException {
        Account account = new Account(1000);
        account.deposit(500);
        System.out.println(account.getBalance());
        try {
            account.withdraw(100);
        }catch (OverdraftException e){
            System.out.println(e.getMessage()+"超标"+e.getDeficit());
        }
    }
}
