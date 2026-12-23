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
    public void buyItem(VegetableShop  vshop, String buy_item , int quant){

    }
    public Buyer(double cash){
        this.cash = cash;
    }
}
