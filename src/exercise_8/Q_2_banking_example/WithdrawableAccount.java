package exercise_8.Q_2_banking_example;
import java.lang.*;
import java.math.*;
public abstract class WithdrawableAccount extends Account{
    public WithdrawableAccount(long account_no){
        super(account_no);
    }
    @Override
    public void deposit(BigDecimal amount){
        System.out.println(amount + "rs is the amount that has been credited to your account");
    }
    public void withdraw(BigDecimal amount,BankingAppWithdrawalService ws ){
        ws.Withdraw(amount );
    }
}
