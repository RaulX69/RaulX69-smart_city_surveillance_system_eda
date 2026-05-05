package citySurveillanceGreenBot;

import org.greenrobot.eventbus.Subscribe;

public class LocalPolice {
    @Subscribe
    public void onGarbageDetected(GarbageEvent event)
    {
        if(event.getEnvironment() == EnvironmentType.PARK)
            System.out.println("Local Police fined a person for throwing " + event.getGarbage() + " in "
                                + event.getLocation() + " park");
        else
            System.out.println("Local Police fined a person for throwing " + event.getGarbage() + " on "
                                + event.getLocation() + " street");
    }
}
