package model;

public abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;

    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }

    @Override
    public abstract String getName();

    @Override
    public abstract String getImageUrl();

    @Override
    public abstract String getDescription();

    @Override
    public abstract double getPrice();
}
