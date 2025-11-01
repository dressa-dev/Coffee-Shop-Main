package model;

public class Milk extends CoffeeDecorator {

    public Milk(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getName() {
        if (coffee == null) {
            return "Leite";
        }
        return coffee.getName() + ", com Leite";
    }

    @Override
    public String getDescription() {
        if (coffee == null) {
            return "Adicionado leite cremoso ao café.";
        }
        return coffee.getDescription() + ", com toque de leite cremoso";
    }

    @Override
    public double getPrice() {
        if (coffee == null) {
            return 2.50;
        }
        return coffee.getPrice() + 2.50;
    }

    @Override
    public String getImageUrl() {
        if (coffee == null) {
            return "milk";
        }
        return coffee.getImageUrl() + "-milk";
    }
}
