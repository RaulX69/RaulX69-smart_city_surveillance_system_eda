package citySurveillanceGreenBot;

import org.greenrobot.eventbus.Subscribe;
import java.util.HashMap;
import java.util.Map;

public class CityInfoDashboard {
    private int speedingFines;
    private int garbageFines;
    private final Map<String, Integer> dict = new HashMap<String, Integer>();

    @Subscribe
    public synchronized void onSpeedingDetected(SpeedingEvent event)
    {
        speedingFines++;
        newIncident(event.getLocation());
    }

    @Subscribe
    public synchronized void onGarbageDetected(GarbageEvent event)
    {
        garbageFines++;
        newIncident(event.getLocation());
    }

    @Subscribe
    public void onPoliceEventDetected(PoliceEvent event)
    {
        //ceva
    }

    private void newIncident(String location)
    {
        int num = dict.getOrDefault(location, 0);
        dict.put(location, num + 1);
    }

    private String mostDangerousLocation()
    {
        String dangLocation = null;
        int max = -1;
        for (HashMap.Entry<String, Integer> entry : dict.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                dangLocation = entry.getKey();
            }
        }
        return dangLocation;
    }

    public void displayInfo()
    {
        System.out.println("---City Information Dashboard---");
        System.out.println("Total Speeding Fines: " + speedingFines);
        System.out.println("Total Garbage Fines: " + garbageFines);
        String dangLocation = mostDangerousLocation();
        if(dangLocation != null)
        {
            System.out.println("Most Dangerous location: " + dangLocation);
        }
    }

}
