package exercise_8.Q_2_banking_example;

import java.math.BigDecimal;

public class CurrentAccount extends WithdrawableAccount{
    public CurrentAccount(long account_no){
        super(account_no);
    }
    @Override
    public void deposit(BigDecimal amount){
        System.out.println(amount + "rs is being credited into your current account");
    }

}
