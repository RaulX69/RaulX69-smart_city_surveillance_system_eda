package citySurveillanceGreenBot;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

public class TrafficPolice {
    protected final EventBus eventBus;

    public TrafficPolice(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    @Subscribe
    public void onSpeedingDetected(SpeedingEvent event)
    {
        System.out.println("Traffic Police fined " + event.getPlateNumber() + " for speeding at " + event.getLocation()
                            + ". Speed: " + event.getSpeed() + " km/h");
        generateEvent();
    }

    public void generateEvent()
    {
        PoliceEvent event = new PoliceEvent();
        eventBus.post(event);
    }
}