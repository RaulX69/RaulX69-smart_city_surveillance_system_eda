package citySurveillanceGreenBot;

import org.greenrobot.eventbus.EventBus;

public class Camera {
    protected final EventBus eventBus;
    protected final String ID;
    protected final String location;

    public Camera(EventBus eventBus, String ID, String location)
    {
        this.eventBus = eventBus;
        this.ID = ID;
        this.location = location;
    }
}
