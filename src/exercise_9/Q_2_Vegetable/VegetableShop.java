package exercise_9.Q_2_Vegetable;

public class VegetableShop {
    String[] veg_list;
    double[] veg_costs; //cost per kg of each of the items
    int[] veg_quants; // stores quantity as per the available substance
    private void checkVeg(String veg) throws NoItemException {
        for(String item : veg_list){
            if(item == veg){
                return;
            }
        }
        throw new NoItemException("that item is not available");
    }
}
