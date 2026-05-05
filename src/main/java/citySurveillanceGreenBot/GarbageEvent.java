package citySurveillanceGreenBot;

public class GarbageEvent {
    private final String camID;
    private final String location;
    private final EnvironmentType environment;
    private final String garbage;

    public GarbageEvent(String camID, String location, EnvironmentType environment, String garbage) {
        this.camID = camID;
        this.location = location;
        this.environment = environment;
        this.garbage = garbage;
    }

    public String getCamID() {
        return camID;
    }

    public String getLocation() {
        return location;
    }

    public EnvironmentType getEnvironment() {
        return environment;
    }

    public String getGarbage() {
        return garbage;
    }
}
