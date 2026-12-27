package exercise_8.Q_2_banking_example;

import java.lang.*;
import java.math.*;
public abstract class Account {
    BigDecimal balance ;
    public BigDecimal get_balance(){
        return balance;
    }
    long Account_no;
    public Account(long account_no,BigDecimal balance){
        this.Account_no = account_no;
        this.balance = balance;
    }
    public void deposit(BigDecimal amount){
        System.out.println(amount +"rs has been credited to your account");
        this.balance = balance.add(amount);
    }
    public long get_Accountno(){
        return Account_no;
    }
}

