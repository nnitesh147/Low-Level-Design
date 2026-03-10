package behavioural.strategy.withStrategy;

public class OffRoadVehicle extends Vehicle {
    OffRoadVehicle(){
        super(new SportCapability());
    }

}
