public class ParkingSpot{
    private int spotNumber;
    private final  ParkingSpotType type;
    private boolean isOccupied=false;
    public ParkingSpot(int spotNumber,ParkingSpotType type){
        this.spotNumber=spotNumber;
        this.type=type;
    }
    public boolean IsOccupied(){
        return this.isOccupied;
    }
}