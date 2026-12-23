package exercise_9.Q_2_Vegetable;
import java.util.*;
import java.lang.*;

class NoMoneyException extends Exception{
    public NoMoneyException(String Description){
        super(Description);
    }
}

class NoItemException extends Exception{
    public NoItemException(String Description){
        super(Description);
    }
}

class NoStockException extends Exception {
    public NoStockException(String Description) {
        super(Description);
    }
}
public class Buyer {
    private double cash;
    public double addMoney(double money){
        this.cash = this.cash + money;
        return cash;
    }
    public double getMoney(){
        return cash;
    }
    public void buyItem(VegetableShop  vshop, String buy_item , int quant) throws NoStockException, NoMoneyException, NoItemException {
        double price = quant * vshop.getPrice(buy_item);
        if(cash < price){
            throw new NoMoneyException("the cash isnt sufficient");
        }
        double amount = vshop.buyItem(buy_item,quant);
        cash = cash - amount;

        System.out.println("amount paid successfully");
        System.out.println("Amount paid "+ amount);
        System.out.println("remaining balance : "+ cash);

    }
    public Buyer(double cash){
        this.cash = cash;
    }
}
