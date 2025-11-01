package model;

public class Chantilly extends CoffeeDecorator {

    public Chantilly(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getName() {
        if (coffee == null) {
            return "Chantilly";
        }
        return coffee.getName() + ", com Chantilly";
    }

    @Override
    public String getDescription() {
        if (coffee == null) {
            return "Cobertura de chantilly leve e doce.";
        }
        return coffee.getDescription() + ", finalizado com chantilly";
    }

    @Override
    public double getPrice() {
        if (coffee == null) {
            return 3.00;
        }
        return coffee.getPrice() + 3.00;
    }

    @Override
    public String getImageUrl() {
        if (coffee == null) {
            return "chantilly";
        }
        return coffee.getImageUrl() + "-chantilly";
    }
}
