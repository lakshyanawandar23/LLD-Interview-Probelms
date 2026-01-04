public class Vehicle{
    private int number;
    private VehicleType type;
    public Vehicle(int number, VehicleType type){
        this.number=number;
        this.type=type;
    }

     //getter function 
     public int getNumber(){
        return this.number;
     }

     public VehicleType getType(){
         return this.type;
     }
} 