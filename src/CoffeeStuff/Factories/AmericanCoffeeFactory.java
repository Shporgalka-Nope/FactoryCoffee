package CoffeeStuff.Factories;

import CoffeeStuff.AbstractCoffee;
import CoffeeStuff.AbstractFactory;
import CoffeeStuff.Coffees.CoffeeTypes;
import CoffeeStuff.Coffees.American.AmericanAmericanoCoffee;
import CoffeeStuff.Coffees.American.AmericanCappucinoCoffee;

public class AmericanCoffeeFactory extends AbstractFactory {

    @Override
    protected AbstractCoffee factoryMethod(CoffeeTypes type) {
        return switch(type) {
            case AMERICANO -> new AmericanAmericanoCoffee();
            case CAPPUCCINO -> new AmericanCappucinoCoffee();
        };
    }
}
