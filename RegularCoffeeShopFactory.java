class RegularCoffeeShopFactory implements CoffeeShopFactory {
    @Override
    public Coffee createCoffee(String type) {
        if (type.equalsIgnoreCase("Espresso")) {
            return new Espresso();
        } else if (type.equalsIgnoreCase("Latte")) {
            return new Latte();
        }
        return null;
    }

    @Override
    public Milk createMilk(String type) {
        if (type.equalsIgnoreCase("Regular")) {
            return new RegularMilk();
        } else if (type.equalsIgnoreCase("Soy")) {
            return new SoyMilk();
        }
        return null;
    }
}