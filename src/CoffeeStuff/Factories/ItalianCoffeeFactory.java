package CoffeeStuff.Factories;

import CoffeeStuff.AbstractCoffee;
import CoffeeStuff.AbstractFactory;
import CoffeeStuff.Coffees.CoffeeTypes;
import CoffeeStuff.Coffees.Italian.ItalianAmericanoCoffee;
import CoffeeStuff.Coffees.Italian.ItalianCappucinoCoffee;

public class ItalianCoffeeFactory extends AbstractFactory {
    @Override
    protected AbstractCoffee factoryMethod(CoffeeTypes type) {
        return switch(type) {
            case AMERICANO -> new ItalianAmericanoCoffee();
            case CAPPUCCINO -> new ItalianCappucinoCoffee();
        };
    }
}
