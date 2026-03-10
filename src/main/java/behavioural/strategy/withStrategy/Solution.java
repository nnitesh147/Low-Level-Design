package behavioural.strategy.withStrategy;

public class Solution {

    public static void main(String[] args){

        Vehicle vehicle = new OffRoadVehicle();

        vehicle.drive();

        vehicle = new NormalGoodsVehicle();

        vehicle.drive();




    }


}
