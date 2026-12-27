package exercise_8.Q_2_banking_example;

import java.math.BigDecimal;

public class FixedTermDepositAccount extends Account{
    public FixedTermDepositAccount(long account_no, BigDecimal balance){
        super(account_no,balance);
    }
    @Override
    public void deposit(BigDecimal amount){
        System.out.println(amount + "rs has been credited to your account");
        this.balance = balance.add(amount);
    }
}
