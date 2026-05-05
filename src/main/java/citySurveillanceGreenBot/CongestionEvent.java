package citySurveillanceGreenBot;

public class CongestionEvent {
    private final String camID;
    private final String location;
    private final int carsNum;

    public CongestionEvent(String camID, String location, int carsNum) {
        this.camID = camID;
        this.location = location;
        this.carsNum = carsNum;
    }

    public String getCamID() {
        return camID;
    }

    public String getLocation() {
        return location;
    }

    public int getCarsNum() {
        return carsNum;
    }
}
