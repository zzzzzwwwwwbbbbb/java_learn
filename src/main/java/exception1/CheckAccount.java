package exception1;

public class CheckAccount extends Account{
    private double overdraftprotection;

    public  CheckAccount(double balance){
        super(balance);
    }
    public CheckAccount(double balance, double protection) {
        super(balance);
        this.overdraftprotection = protection;
    }

    @Override
    public void withdraw(double amt) throws OverdraftException {
        if (amt > balance+overdraftprotection){
            double deficit = amt-(balance+overdraftprotection);
            throw new OverdraftException("超支了",deficit);
        }else if (amt<balance+overdraftprotection&&amt>balance){
            overdraftprotection-=(amt-balance);
            balance=0;
        }else if (amt == balance+overdraftprotection){
            balance=0;
            overdraftprotection=0;
        }else {
            balance-=amt;
        }
        System.out.println("取钱"+amt+"余额剩余"+balance+"额度剩余"+overdraftprotection);
    }

    public double getOverdraftprotection(){
        return overdraftprotection;
    }

    public static void main(String[] args) throws OverdraftException {
        CheckAccount checkAccount = new CheckAccount(500,1000);
        System.out.println(checkAccount.getOverdraftprotection());
        checkAccount.deposit(500);
        try {
            checkAccount.withdraw(200);
        }catch (OverdraftException e){
            System.out.println(e.getMessage()+"超额"+e.getDeficit());
        }
    }
}
