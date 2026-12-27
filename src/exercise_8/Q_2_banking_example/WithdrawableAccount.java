package exercise_8.Q_2_banking_example;
import java.lang.*;
import java.math.*;
public abstract class WithdrawableAccount extends Account{
    public WithdrawableAccount(long account_no,BigDecimal  balance){
        super(account_no,balance);
    }
    @Override
    public void deposit(BigDecimal amount){
        System.out.println(amount + "rs is the amount that has been credited to your account");
        this.balance = balance.add(amount);
    }
    public void withdraw(BigDecimal amount,BankingAppWithdrawalService ws ){
        if(balance.compareTo(amount) == -1){
            System.out.println("this is not possible , not enough balance");
            return;
        }
        ws.Withdraw(amount);
        this.balance = balance.subtract(amount);
    }
}
