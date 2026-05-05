package citySurveillanceGreenBot;

import org.greenrobot.eventbus.Subscribe;

public class NavigationApp {
    @Subscribe
    public void onCongestionDetected(CongestionEvent event)
    {
        System.out.println("Congestion detected at " + event.getLocation() + " with "
                            + event.getCarsNum() + " cars involved");
    }
}
