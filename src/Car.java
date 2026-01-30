public class Car extends Vehicle{
    public String brand;

    public void honk(){
        System.out.println("Honk, honk!");
    }

    //Get and Set Methods for brand
    public void setBrand(String brand){
        this.brand = brand;
    }
    public String getBrand(){
        return brand;
    }

    public void displayInfo(){
        System.out.println("Car Info:");
        System.out.println("Number of Wheels: " + getNumberOfWheels());
        System.out.println("Color: " + getColor());
        System.out.println("Engine Size: " + getEngineSize());
        System.out.println("Fuel Type: " + getFuelType());
        System.out.println("Brand: " + getBrand());

    }
}
