public class Main {
    public static void main(String[] args){
        Vehicle vehicle1 = new Vehicle();
        Car car1 = new Car();
        //car1 obj method test
        car1.setNumberOfWheels(6);
        car1.setColor("Matte Black");
        car1.setEngineSize(5);
        car1.setFuelType("Diesel");
        car1.setBrand("Ram");
        car1.displayInfo();
        car1.honk();
        //vehicle1 obj method test (undisplayed)
        vehicle1.setNumberOfWheels(4);
        vehicle1.setColor("Matte Black");
        vehicle1.setEngineSize(2);
        vehicle1.setFuelType("Premium");
        vehicle1.getNumberOfWheels();
        vehicle1.getColor();
        vehicle1.getEngineSize();
        vehicle1.getFuelType();
    }

}

