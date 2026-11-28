import CoffeeStuff.*;
import CoffeeStuff.Coffees.CoffeeTypes;
import CoffeeStuff.Factories.AmericanCoffeeFactory;
import CoffeeStuff.Factories.ItalianCoffeeFactory;

public class Main {
    static void main() {
        AbstractFactory cafe = new AmericanCoffeeFactory();
        AbstractCoffee coffee = cafe.cookCoffee(CoffeeTypes.AMERICANO);
        coffee.DrinkCoffee();

        coffee = cafe.cookCoffee(CoffeeTypes.CAPPUCCINO);
        coffee.DrinkCoffee();

        cafe = new ItalianCoffeeFactory();
        coffee = cafe.cookCoffee(CoffeeTypes.AMERICANO);
        coffee.DrinkCoffee();

        coffee = cafe.cookCoffee(CoffeeTypes.CAPPUCCINO);
        coffee.DrinkCoffee();
    }
}
