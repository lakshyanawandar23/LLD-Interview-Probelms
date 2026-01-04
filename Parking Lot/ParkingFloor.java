import java.util.*;

public class ParkingFloor{
    private final int floorNumber;
    private final List<ParkingSpot> parkingSpots;

    public ParkingFloor(int floorNumber, List<ParkingSpot> parkingSpots){
        this.floorNumber = floorNumber;
        this.parkingSpots = parkingSpots;
    }
    public Optional<ParkingSpot> findAvailableSpot(VehicleType vehicleType){
        for(ParkingSpot spot : parkingSpots){
            if(spot.isOccupied() && spot.getSpotType().canFitVehicle(vehicleType)){
                return Optional.of(spot);
            }
        }
        return Optional.empty();
    }
}