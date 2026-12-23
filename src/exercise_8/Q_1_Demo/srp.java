package exercise_8.Q_1_Demo;

class BreadBaker{
    public void bakeBread(){
        System.out.println("baking high quality bread... ");
    }
}

class InventoryManager{
    public void manageInventory(){
        System.out.println("Managing inventory... ");
    }
}
class SupplyOrder{
    public void Supplying_orders(){
        System.out.println("the orders are being supplied");
    }
}

public class srp {
    public static void main(String[] args){
        BreadBaker bb = new BreadBaker();
        bb.bakeBread();
        InventoryManager im = new InventoryManager();
        im.manageInventory();
        SupplyOrder so = new SupplyOrder();
        so.Supplying_orders();
        
    }

}
