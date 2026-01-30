public class Vehicle{
    //Vehicle attributes
    public int numberOfWheels;
    public String color;
    public float engineSize;
    public String fuelType;

    //No-args Constructor
    public Vehicle(){
        this.numberOfWheels = 0;
        this.color = "N/A";
        this.engineSize = 0;
        this.fuelType = "N/A";
    }

    //Set Methods
    public void setNumberOfWheels(int numberOfWheels){
        this.numberOfWheels = numberOfWheels;
    }
    public void setColor(String color){
        this.color = color;
    }
    public void setEngineSize(float engineSize){
        this.engineSize = engineSize;
    }
    public void setFuelType(String fuelType){
        this.fuelType = fuelType;
    }

    //Get Methods
    public int getNumberOfWheels(){
        return numberOfWheels;
    }
    public String getColor(){
        return color;
    }
    public float getEngineSize(){
        return engineSize;
    }
    public String getFuelType(){
        return fuelType;
    }
}
