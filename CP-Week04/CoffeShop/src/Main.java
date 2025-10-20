public class Main {
	
	public static void main(String[] args) throws InterruptedException {
		CoffeeShop coffeeShop = new CoffeeShop(5);
		Runnable customer = new Customer(coffeeShop);
		Runnable barista = new Barista(coffeeShop);
		Thread[] customerThreads = new Thread[5];
		Thread[] baristaThreads = new Thread[2];
		
		for (int i = 0; i < customerThreads.length; i++) {
			customerThreads[i] = new Thread(customer, "Customer");
		}
		
		for (int i = 0; i < baristaThreads.length; i++) {
			baristaThreads[i] = new Thread(barista, "Barista");
		}
		
		for (Thread thread : customerThreads) {
			thread.start();
		}
		
		for (Thread thread : baristaThreads) {
			thread.start();
		}
		
		for (Thread thread : customerThreads) {
			thread.join(); //Telling he main thread to wait until all the Customers(Producers) are done.
		}
		
		for (Thread thread : customerThreads) {
			System.out.println(thread.getName() + "State of Customer Thread: " + thread.getState());
		}
		
		coffeeShop.done();
		
		for (Thread thread : baristaThreads) {
			thread.join();
		}
		
		for (Thread thread : baristaThreads) {
			System.out.println(thread.getName() + "State of Barista Thread: " + thread.getState());
		}
		
		System.out.println("=====Customers and Barista are Done=====");
	}
}
