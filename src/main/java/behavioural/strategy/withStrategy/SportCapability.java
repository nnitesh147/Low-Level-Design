package behavioural.strategy.withStrategy;

public class SportCapability implements VehicleStrategy {

    @Override
    public void drive() {
        System.out.println("Sports capability");
    }
}
