package citySurveillanceGreenBot;

public class SpeedingEvent {
    private final String camID;
    private final String location;
    private final String plateNumber;
    private final int speed;

    public SpeedingEvent(String camID, String location, String plateNumber, int speed) {
        this.camID = camID;
        this.location = location;
        this.plateNumber = plateNumber;
        this.speed = speed;
    }

    public String getCamID() {
        return camID;
    }

    public String getLocation() {
        return location;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public int getSpeed() {
        return speed;
    }
}
