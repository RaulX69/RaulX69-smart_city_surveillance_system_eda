package citySurveillanceGreenBot;

import org.greenrobot.eventbus.EventBus;

import java.util.Random;

public class TrafficCamera extends Camera implements Runnable{
    private final Random random = new Random();
    private volatile boolean running = true;

    public TrafficCamera(EventBus eventBus, String ID, String location) {
        super(eventBus, ID, location);
    }

    public void run()
    {
        while(running)
        {
            try {
                Thread.sleep(1000 + random.nextInt(2000));
                roadCongestion(100);

                Thread.sleep(1000 + random.nextInt(2000));
                roadCongestion(83);

                Thread.sleep(1000 + random.nextInt(2000));
                roadCongestion(137);

                Thread.sleep(1000 + random.nextInt(2000));
                roadCongestion(150);

                Thread.sleep(1000 + random.nextInt(2000));
                roadCongestion(60);

                Thread.sleep(1000 + random.nextInt(2000));
                roadCongestion(80);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                running = false;
            }
        }
    }

    public void roadCongestion(int carsNum)
    {
        CongestionEvent event = new CongestionEvent(ID, location, carsNum);
        eventBus.post(event);
    }
}
