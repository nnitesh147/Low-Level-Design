package behavioural.decorator;

public class Restro {

    public static void main(String[] args){

        BasePizza pizza = new FarmHousePizza();
        pizza = new ExtraCheeseTopping(pizza);
        pizza = new JalpenosTopping(pizza);
        System.out.println(pizza.cost());
    }

}
