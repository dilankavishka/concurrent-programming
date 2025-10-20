public class Barista implements Runnable {
	
	private CoffeeShop coffeeShop;
	
	public Barista(CoffeeShop coffeeShop) {
		this.coffeeShop = coffeeShop;
	}
	
	@Override
	public void run() {
		while (true) {
			String order = coffeeShop.processOrder();
			if (order == null) {
				break;
			}
			System.out.println("Order: " + order + " Completed!");
		}
	}
	
}
