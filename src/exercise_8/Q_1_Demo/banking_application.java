package exercise_8.Q_1_Demo;

import java.math.BigDecimal;

abstract class Account{
    protected abstract void deposit(BigDecimal amount);
    protected abstract void withdraw(BigDecimal amount);
}

class BankingAppWithdrawlService{
    private Account account;
    public BankingAppWithdrawlService(Account account){
        this.account = account;
    }
    public void withdraw(BigDecimal amount){
        account.withdraw(amount);
    }
}
class FixedTermDepositAccount extends Account{
    @Override
    protected void deposit(BigDecimal amount){
        //deposit into this account
    }
    @Override
    protected  void withdraw(BigDecimal amount){
        throw new UnsupportedOperationException("Withdraws are not supported by FixedtermDepositAccount ");
    }
}
public class banking_application {
    public static void main(String[] args){
        Account myFixedTermDeposit =  new FixedTermDepositAccount();
        myFixedTermDeposit.deposit(new BigDecimal(1000.00));

        BankingAppWithdrawlService withdrawlService = new BankingAppWithdrawlService(myFixedTermDeposit);
        withdrawlService.withdraw(new BigDecimal(100.00));
    }
}


