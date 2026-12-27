package exercise_8.Q_2_banking_example;

import java.math.BigDecimal;

public class SavingsAccount extends WithdrawableAccount{
    public SavingsAccount(long account_no, BigDecimal balance ){
        super(account_no,balance);
    }
    @Override
    public void deposit(BigDecimal amount){
        System.out.println(amount + "rs is being credited into your savings account");
        this.balance = balance.add(amount);
    }

}
