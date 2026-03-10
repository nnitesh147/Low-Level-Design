package behavioural.strategy.withStrategy;

public class NormalCapability implements VehicleStrategy {


    @Override
    public void drive() {
        System.out.println("Normal Capability");
    }
}
