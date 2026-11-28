package CoffeeStuff;

import CoffeeStuff.Coffees.CoffeeTypes;

public abstract class AbstractFactory {
    public AbstractCoffee cookCoffee(CoffeeTypes type) {
        System.out.println("> Ordered coffee of type " + type);
        return factoryMethod(type);
    }

    protected abstract AbstractCoffee factoryMethod(CoffeeTypes type);
}
