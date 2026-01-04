import java.util.*;

public class ParkingLot{
    private final List<ParkingFloor> parkingFloors;

    public ParkingLot(List<ParkingFloor> parkingFloors){
        this.parkingFloors = parkingFloors;
    }

    public Optional<ParkingSpot> findAvailableSpot(VehicleType vehicleType){
        for(ParkingFloor floor : parkingFloors){
            Optional<ParkingSpot> spot = floor.findAvailableSpot(vehicleType);
            if(spot.isPresent()){
                return spot;
            }
        }
        return Optional.empty();
    }
}