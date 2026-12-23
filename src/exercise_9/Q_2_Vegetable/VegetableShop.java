package exercise_9.Q_2_Vegetable;

public class VegetableShop {
    String[] veg_list = {"cauliflower","tomato", "carrot"};
    double[] veg_costs  = {0,0,0}; //cost per kg of each of the items
    int[] veg_quants = {0,0,0}; // stores quantity as per the available substance
    private void checkVeg(String veg) throws NoItemException {
        for(String item : veg_list){
            if(item.equalsIgnoreCase(veg)){
                return;
            }
        }
        throw new NoItemException("that item is not available");
    }
    public void listVeg(){
        for(int i =0 ; i<veg_list.length ; i++){
            System.out.println(1+") " + veg_list[i] + "  " + veg_costs[i] + "rs  ");
        }
    }

    public void addVeg(String veg , int qty) throws NoItemException{
        int i =0;
        for(String item : veg_list){
            if(item.equalsIgnoreCase(veg)){
                veg_quants[i] = veg_quants[i] + qty;
                return;
            }
            i++;
        }
        throw new NoItemException("the vegetable listed isnt available");
    }

    public void setPrice(String veg , double price) throws NoItemException{
        int i =0;
        for(String item : veg_list){
            if(item.equalsIgnoreCase(veg)){
                veg_costs[i] = price;
                return;
            }
            i++;
        }
        throw new NoItemException("the item chosen is not available");
    }

    public double getPrice(String veg)  throws NoItemException{
        int i =0;
        for(String item: veg_list){
            if(item.equalsIgnoreCase(veg)){
                return veg_costs[i];
            }
            i++;
        }
        throw new NoItemException("the item listed isnt available");
    }

    public double buyItem(String veg, int qty) throws NoStockException{
        int i =0;
        int j =0;
        int available_qty =0;
        for(String item: veg_list){
            if(item.equalsIgnoreCase(veg)){
                available_qty = veg_quants[i];
                j =i;
                break;
            }
            i++;
        }
        if(available_qty >= qty){
            veg_quants[j] = veg_quants[j] - qty;
            double price = qty*veg_costs[j];
            System.out.println(price + "rs is the amount being charged here to the buyer ");
            return price;
        }
        else{
            throw new NoStockException("the stock is less than the quantity demanded , available stock : " + veg_quants[i]);
        }

    }
}
