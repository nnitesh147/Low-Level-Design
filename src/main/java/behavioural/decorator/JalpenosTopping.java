package behavioural.decorator;

public class JalpenosTopping extends ToppingDecorator {

    BasePizza basePizza;

    public JalpenosTopping(BasePizza basePizza) {
        this.basePizza = basePizza;
    }

    @Override
    public int cost() {
        return basePizza.cost() + 40;
    }
}
