public class CoffeeStore {
    public static void main(String[] args) {
        CoffeeShopFactory factory = new RegularCoffeeShopFactory();
        Coffee coffee = factory.createCoffee("Latte");
        Milk milk = factory.createMilk("Regular");

        coffee.brew();  // Outputs: Brewing Latte
        milk.addMilk(); // Outputs: Adding Soy Milk
    }
}