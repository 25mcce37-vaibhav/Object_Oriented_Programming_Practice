package exercise_9.Q_2_Vegetable;// source code is adapted from a lab exercise provided by a colleague at UoH, on 21-03-2021. URL is not being provided deliberately. -- Satish Srirama

import java.util.Scanner;

public class VegMain {
    public static void main (String args[]) throws NoItemException {
		Buyer shopper = new Buyer (150);
		VegetableShop vshop = new VegetableShop ();
		
		/////////////////////////////////
		// Add few vegetables to the shop with respective quantities
		// Either from keyboard input or directly
		// Set prices for all these vegetables
		///////////////////////////////

		vshop.addVeg("tomato",10);
		vshop.setPrice("tomato",10);
		vshop.addVeg("carrot",10);
		vshop.setPrice("carrot",15);
		vshop.addVeg("cauliflower",10);
		vshop.setPrice("cauliflower",20);


		
		String to_buy;
		int qty = 1;
		boolean eoi = false;
		Scanner read_kbd = new Scanner (System.in);

		vshop.listVeg();
		System.out.println("Cash in Wallet: " + shopper.getMoney());

		try {
			do {
			System.out.print ("Enter Vegetable to Buy: ");
			to_buy = read_kbd.next ();
			if (!to_buy.equals("Done")) {
				eoi = false;
				System.out.print ("Enter Quantity (in Kg): ");
				qty = read_kbd.nextInt();
				shopper.buyItem (vshop, to_buy, qty);
				System.out.println("Cash in Wallet: " + shopper.getMoney());
			} else
				eoi = true;
			} while (!eoi);
		} catch (ArithmeticException nse) {
			System.out.println (nse);
		} catch (NoStockException e) {
            throw new RuntimeException(e);
        } catch (NoMoneyException e) {
            throw new RuntimeException(e);
        }
    }
}
