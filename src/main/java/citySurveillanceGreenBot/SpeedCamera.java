package citySurveillanceGreenBot;

import org.greenrobot.eventbus.EventBus;

import java.util.Random;

public class SpeedCamera extends Camera implements Runnable{
    private final Random random = new Random();
    private volatile boolean running = true;

    public SpeedCamera(EventBus eventBus, String ID, String location)
    {
        super(eventBus, ID, location);
    }

    public void run()
    {
        while(running)
        {
            try {
                Thread.sleep(1000 + random.nextInt(2000));
                caughtSpeedingCar("HD-26-TOP", 73);

                Thread.sleep(1000 + random.nextInt(2000));
                caughtSpeedingCar("TM-33-ABC", 101);

                Thread.sleep(1000 + random.nextInt(2000));
                caughtSpeedingCar("CT-01-QWE",110);

                Thread.sleep(1000 + random.nextInt(2000));
                caughtSpeedingCar("TM-42-PCH",79);

                Thread.sleep(1000 + random.nextInt(2000));
                caughtSpeedingCar("MH-10-SPE",99);

                Thread.sleep(1000 + random.nextInt(2000));
                caughtSpeedingCar("DJ-99-HGH",85);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                running = false;
            }
        }
    }

    public void caughtSpeedingCar(String plateNumber, int speed)
    {
        SpeedingEvent event = new SpeedingEvent(ID, location, plateNumber, speed);
        eventBus.post(event);
    }
}
